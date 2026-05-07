# jarpUsuarios — API REST de Gestión de Usuarios

API REST desarrollada con **Spring Boot 4** para gestionar una lista de usuarios en memoria. Proyecto del Taller Básico de Spring Boot.

---

## Tecnologías utilizadas

| Tecnología | Versión |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.6 |
| Spring Web MVC | (incluido en Spring Boot) |
| springdoc-openapi (Swagger) | 2.8.5 |
| Maven | (wrapper incluido) |

---

## Estructura del proyecto

```
jarpUsuarios/
├── src/
│   └── main/
│       └── java/com/romero/jarpUsuarios/
│           ├── JarpUsuariosApplication.java   # Clase principal
│           ├── controller/
│           │   └── UsuarioController.java     # Endpoints REST
│           ├── model/
│           │   └── Usuario.java               # Entidad Usuario
│           ├── repository/
│           │   └── UsuarioRepository.java     # Almacenamiento en memoria
│           └── service/
│               └── UsuarioService.java        # Lógica de negocio
├── pom.xml
└── README.md
```

---

##  Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd jarpUsuarios
   ```

2. Actualizar dependencias Maven:
   ```bash
   mvn clean install
   # o en Eclipse: clic derecho en el proyecto → Maven → Update Project
   ```

3. Ejecutar la aplicación:
   ```bash
   mvn spring-boot:run
   ```

4. La aplicación estará disponible en: `http://localhost:8080`

---

## Modelo de datos — Usuario

```json
{
  "id":     123,
  "nombre": "Juan",
  "correo": "juan@correo.com",
  "edad":   25
}
```

| Campo    | Tipo    | Descripción              |
|----------|---------|--------------------------|
| `id`     | Long    | Identificador único      |
| `nombre` | String  | Nombre del usuario       |
| `correo` | String  | Correo electrónico       |
| `edad`   | int     | Edad del usuario         |

---

## Endpoints disponibles

La aplicación expone los siguientes endpoints bajo la ruta base `/users`:

---

### 1. `GET /users` — Listar todos los usuarios

Retorna la lista completa de usuarios almacenados en memoria.

- **URL:** `http://localhost:8080/users`
- **Método:** `GET`
- **Body requerido:** No
- **Respuesta exitosa:** `200 OK`

**Ejemplo de respuesta:**
```json
[
  { "id": 111, "nombre": "Pepe",    "correo": "Pepe@gmail.com",    "edad": 19 },
  { "id": 222, "nombre": "Ana",     "correo": "Ana@gmail.com",     "edad": 21 },
  { "id": 333, "nombre": "Andres",  "correo": "Andres@gmail.com",  "edad": 18 },
  { "id": 444, "nombre": "Cristian","correo": "cristian@gmail.com","edad": 22 }
]
```

---

### 2. `POST /users` — Crear un nuevo usuario

Agrega un nuevo usuario a la lista en memoria.

- **URL:** `http://localhost:8080/users`
- **Método:** `POST`
- **Content-Type:** `application/json`
- **Body requerido:** Sí

**Ejemplo de body (JSON):**
```json
{
  "id": 555,
  "nombre": "Laura",
  "correo": "laura@correo.com",
  "edad": 24
}
```

**Respuesta exitosa:** `200 OK`
```
Usuario creado
```

---

### 3. `DELETE /users/{id}` — Eliminar un usuario por ID

Elimina el usuario que coincida con el `id` especificado en la URL.

- **URL:** `http://localhost:8080/users/{id}`
- **Método:** `DELETE`
- **Parámetro de ruta:** `id` (Long) — ID del usuario a eliminar
- **Body requerido:** No

**Respuesta — usuario encontrado y eliminado:** `200 OK`
```
Usuario eliminado
```

**Respuesta — usuario no encontrado:** `200 OK`
```
Usuario no encontrado
```

**Ejemplo:**
```
DELETE http://localhost:8080/users/111
```

---


##  Documentación interactiva — Swagger UI

Con la dependencia `springdoc-openapi-starter-webmvc-ui` agregada al `pom.xml`, puedes explorar y probar todos los endpoints de forma visual:

```
http://localhost:8080/swagger-ui/index.html
```

También puedes consultar el esquema OpenAPI en formato JSON:
```
http://localhost:8080/v3/api-docs
```

---

## Autor

**Joseph Alejandro Romero Porras **  

Código: 20232578120

Institución: Universidad Distrital Francisco José de Caldas

Carrera: Sistematizacion de Datos

Asignatura: Programación por componentes


