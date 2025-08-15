# challenge-Forohub
Aplicación Backend ForoHub
Descripción: ForoHub es una aplicación backend desarrollada con Java y Spring Boot. Su propósito es gestionar un foro técnico donde los usuarios pueden crear tópicos, responder preguntas y administrar contenido educativo. Está diseñada como base para seminarios sobre APIs REST, autenticación JWT y relaciones entre entidades.
Características principales:
- Autenticación basada en JWT usando correo electrónico
- Gestión de usuarios con roles (ADMIN, EDITOR, etc.)
- Creación, edición y eliminación de tópicos
- Publicación y administración de respuestas asociadas a cada tópico
- Asociación de tópicos con cursos temáticos
- API REST estructurada para pruebas con Insomnia o Postman
Endpoints disponibles:
Tópicos (/topicos)
GET     /topicos             - Listar todos los tópicos POST    /topicos  - Crear un nuevo tópico
PUT    /topicos/{id} - Actualizar título y mensaje de un tópico
DELETE  /topicos/{id}        - Eliminar un tópico por ID Respuestas (/respuestas)
GET     /respuestas/{id}     - Obtener respuestas de un tópico
POST    /respuestas          - Crear una nueva respuesta
DELETE  /respuestas/{id}     - Eliminar una respuesta  Usuarios (/usuarios)
POST    /usuarios            - Registrar nuevo usuario
GET     /usuarios            - Listar usuarios (requiere rol ADMIN) Autenticación (/auth)
POST    /auth/login    - Iniciar sesión y obtener token JWT
GET   /auth/perfil    - Obtener datos del usuario autenticado


Tecnologías utilizadas:
- Java 17
- Spring Boot 3
- Spring Security
- JWT (JSON Web Token)
- JPA / Hibernate
- Base de datos PostgreSQL o H2 (según entorno)
- Maven
Requisitos:
- JDK 17 instalado
- PostgreSQL configurado (si se usa en producción)
- Maven para compilar y ejecutar
Instrucciones básicas:
- Clonar el repositorio
- Configurar el archivo application.properties con los datos de conexión
- Ejecutar con Maven: mvn spring-boot:run
- Probar los endpoints con Insomnia o Postman
Notas: Este backend está pensado para ser utilizado en laboratorios educativos. Se recomienda adaptar los controladores y servicios según el nivel técnico de los alumnos. El código incluye ejemplos de validación, manejo de errores y buenas prácticas en diseño REST.


