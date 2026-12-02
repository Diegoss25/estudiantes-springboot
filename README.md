# Sistema de Gestión de Estudiantes

Aplicación de escritorio desarrollada en **Java 24** y **Spring Boot** con interfaz gráfica en **Java Swing** y persistencia de datos en **MySQL**. Permite registrar y administrar información de estudiantes conectándose directamente a una base de datos relacional mediante Spring Data JPA.

## Tecnologías Utilizadas

* **Lenguaje:** Java 24
* **Framework:** Spring Boot 4.2.0 (Spring Data JPA)
* **Interfaz Gráfica:** Java Swing (IntelliJ IDEA UI Designer)
* **Base de Datos:** MySQL 8.0
* **Gestor de Dependencias:** Maven
* **Librerías Adicionales:** Lombok, MySQL Connector/J

## Estructura del Proyecto

```text
src/main/java/com/etitc/estudiantes/
├── modelo/
│   └── Estudiante.java             # Entidad JPA mapeada a la tabla de estudiantes
├── repositorio/
│   └── EstudianteRepositorio.java  # Interfaz JpaRepository para operaciones CRUD
├── servicio/
│   ├── IEstudianteServicio.java    # Contrato de la capa de servicio
│   └── EstudianteServicio.java     # Implementación de la lógica de negocio
├── vista/
│   ├── EstudianteForm.java         # Lógica y eventos del formulario Swing
│   └── EstudianteForm.form         # Diseño visual de la interfaz
└── EstudiantesApplication.java     # Clase principal de arranque de Spring Boot y Swing
```

## Requisitos Previos

1. **JDK 24** instalado y configurado en el `PATH`.
2. **MySQL Server 8.0+** en ejecución en el puerto `3306`.
3. **IntelliJ IDEA** (recomendado para compilar los formularios `.form` del UI Designer) o Maven.

## Configuración de la Base de Datos

1. Crea la base de datos en MySQL:
   ```sql
   CREATE DATABASE estudiantes_db;
   ```
2. Verifica que tu archivo `src/main/resources/application.properties` tenga tus credenciales locales correctas:
   ```properties
   spring.application.name=estudiantes
   spring.datasource.url=jdbc:mysql://localhost:3306/estudiantes_db
   spring.datasource.username=root
   spring.datasource.password=123456
   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

   spring.jpa.hibernate.ddl-auto=none
   spring.jpa.show-sql=true
   spring.main.web-application-type=none
   ```
   *(Nota: Si la tabla aún no existe en tu base de datos, cambia temporalmente `spring.jpa.hibernate.ddl-auto=update` en el primer arranque para que Hibernate la genere automáticamente).*

## Ejecución

1. Clona este repositorio:
   ```bash
   git clone [https://github.com/Diegoss25/estudiantes-springboot.git](https://github.com/Diegoss25/estudiantes-springboot.git)
   ```
2. Abre el proyecto en **IntelliJ IDEA**, espera a que Maven descargue las dependencias y ejecuta la clase `EstudiantesApplication.java`.
3. Ingresa los datos del estudiante (**Nombre**, **Apellido**, **Teléfono** y **Email**) y haz clic en **Guardar** para almacenarlo en MySQL (el ID se genera de forma autoincremental).

## Autor

* **Diego Steban Sierra Muñoz** — [GitHub (@Diegoss25)](https://github.com/Diegoss25)