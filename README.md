# Articulo API MySQL

## Descripción del proyecto

API REST para la gestión de artículos, desarrollada con Spring Boot. Permite crear, consultar, actualizar y eliminar artículos (operaciones CRUD), que se guardan en una base de datos MySQL a través de Spring Data JPA.

El proyecto sigue una arquitectura en capas:

- **Controller**: expone los endpoints REST.
- **Service**: contiene la lógica de negocio.
- **Repository**: accede a la base de datos con Spring Data JPA.
- **Entity**: representa la tabla `articulo` de la base de datos.

## Tecnologías utilizadas

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA (Hibernate)
- MySQL (driver `mysql-connector-j`)
- Maven
- Visual Studio Code (entorno de desarrollo) con Extension Pack for Java
- Postman (pruebas de los endpoints)

## Requisitos para ejecutar la aplicación

- JDK 17 instalado.
- Maven 3.6.3 o superior (o el Maven Wrapper `mvnw` incluido en el proyecto).
- MySQL Server en ejecución (puerto 3306 por defecto).
- Un cliente de MySQL para crear la base (MySQL Workbench o la consola `mysql`).
- Visual Studio Code con la extensión **Extension Pack for Java** (opcionalmente **Spring Boot Extension Pack**).
- Postman o similar para probar los endpoints (opcional).

## Instrucciones de configuración de MySQL

1. Iniciá el servidor MySQL.

2. Creá la base de datos desde MySQL Workbench o desde la consola (`mysql -u root -p`):

   ```sql
   CREATE DATABASE articulos_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

3. (Opcional) Creá un usuario propio para la aplicación:

   ```sql
   CREATE USER 'app_user'@'localhost' IDENTIFIED BY 'tu_password';
   GRANT ALL PRIVILEGES ON articulos_db.* TO 'app_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

4. Configurá la conexión en `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/articulos_db
   spring.datasource.username=app_user
   spring.datasource.password=tu_password
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

   Reemplazá `app_user` y `tu_password` por tus credenciales (o usá `root` y su contraseña). Con `ddl-auto=update`, Hibernate crea las tablas automáticamente al iniciar la aplicación; la base de datos en sí debe existir previamente.

## Instrucciones de ejecución

### Desde Visual Studio Code

1. Instalá la extensión **Extension Pack for Java** (y, opcionalmente, **Spring Boot Extension Pack**).
2. Abrí la carpeta del proyecto con `File > Open Folder` y esperá a que se carguen las dependencias de Maven.
3. Verificá que el JDK configurado sea Java 17 (`Ctrl + Shift + P` > `Java: Configure Java Runtime`).
4. Ejecutá la clase principal `ArticuloApiMysqlApplication` con el botón **Run** que aparece sobre el método `main`, o desde el panel **Spring Boot Dashboard**.

### Desde la terminal

Con Maven instalado:

```bash
mvn clean install
mvn spring-boot:run
```

O con el Maven Wrapper incluido en el proyecto (en Windows usar `mvnw.cmd`):

```bash
./mvnw spring-boot:run
```

La aplicación queda disponible en `http://localhost:8080`.

## Listado de endpoints disponibles

URL base: `http://localhost:8080/articulos`

| Método | Endpoint          | Descripción                      | Respuestas                                      |
|--------|-------------------|----------------------------------|-------------------------------------------------|
| GET    | `/articulos`      | Lista todos los artículos        | `200 OK` con la lista, `204 No Content` si no hay artículos |
| GET    | `/articulos/{id}` | Busca un artículo por su id      | `200 OK` con el artículo, `404 Not Found` si no existe |
| POST   | `/articulos`      | Crea un nuevo artículo           | `201 Created` con el artículo creado            |
| PUT    | `/articulos/{id}` | Actualiza un artículo existente  | `200 OK` con el artículo actualizado, `404 Not Found` si no existe |
| DELETE | `/articulos/{id}` | Elimina un artículo              | `204 No Content`, `404 Not Found` si no existe  |

### Ejemplo de cuerpo para POST y PUT

```json
{
  "nombre": "Teclado",
  "precio": 25000
}
```

## Grabación del proyecto

Link del video en YouTube: [COMPLETAR_LINK_AQUI](https://www.youtube.com/)
