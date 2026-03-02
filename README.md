# 🔐 API Seguridad JWT - Spring Boot

Backend REST desarrollado con Spring Boot que implementa autenticación y autorización mediante JWT (JSON Web Token).

🔗 Frontend del proyecto:
https://github.com/jara96/frontend-cursos-react

---

## 🚀 Stack Tecnológico

- Java 17
- Spring Boot 3
- Spring Security
- Spring Data JPA
- Hibernate
- JWT (JJWT 0.11.5)
- MySQL
- Swagger / OpenAPI (springdoc)
- Lombok
- Maven

---

## 📌 Funcionalidades

- Registro de usuarios
- Login con generación de JWT
- Validación de token en cada request
- Autorización por roles (ADMIN / USER)
- Encriptación de contraseñas con BCrypt
- Documentación automática con Swagger
- Arquitectura en capas (Controller / Service / Repository)

---

## 📄 Documentación API

Una vez iniciado el proyecto, la documentación interactiva está disponible en:

http://localhost:8080/swagger-ui.html

Permite probar los endpoints directamente desde el navegador.

---

## ⚙️ Configuración

Editar `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/seguridad
spring.datasource.username=root
spring.datasource.password=12345

jwt.secret=mi_clave_super_secreta

▶️ Cómo ejecutar

Clonar repositorio

Crear base de datos en MySQL

Ejecutar:

mvn spring-boot:run

API disponible en:

http://localhost:8080

🏗️ Arquitectura

Controller → Exposición de endpoints

Service → Lógica de negocio

Repository → Acceso a datos

Security → Configuración JWT y filtros

DTO → Transferencia de datos

Entity → Modelado de base de datos

🎯 Objetivo

Proyecto desarrollado como práctica profesional para implementar seguridad en APIs REST utilizando JWT, control de roles y documentación con OpenAPI.

👨‍💻 Autor

Fernando Jara
