package com.fernando.prueba_seguridad.service;

import com.fernando.prueba_seguridad.dto.AdminCreateUserRequest;
import com.fernando.prueba_seguridad.dto.LoginRequest;
import com.fernando.prueba_seguridad.model.Rol;
import com.fernando.prueba_seguridad.model.Usuario;
import com.fernando.prueba_seguridad.repository.RolRepository;
import com.fernando.prueba_seguridad.repository.UsuarioRepository;
import com.fernando.prueba_seguridad.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public String crearUsuarioPorAdmin(AdminCreateUserRequest request) {

        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        Rol rol = rolRepository.findByNombre(request.getRol())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(rol))
                .build();

        usuarioRepository.save(usuario);

        return "Usuario creado correctamente por admin";
    }

    public String login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return jwtService.generateToken(usuario);
    }
}