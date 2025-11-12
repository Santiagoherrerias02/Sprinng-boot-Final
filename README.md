# 🛒 API REST de Productos - Spring Boot

## 📄 Descripción del Proyecto

API REST completa y profesional para la gestión de productos de un sistema de e-commerce. Implementa arquitectura en capas, validaciones, manejo de errores, persistencia con Spring Data JPA y documentación interactiva con Swagger.

**Trabajo Práctico** de la asignatura **Programación III** - Tecnicatura Universitaria en Programación - UTN FRM.

---

## ⚙️ Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.3.5**
- **Spring Data JPA** (Persistencia)
- - **H2 Database** (Base de datos en memoria)
- **Bean Validation** (Validaciones)
- **Springdoc OpenAPI 2.3.0** (Swagger/Documentación)
- **Lombok** (Reducción de código boilerplate)
- **Gradle** (Gestión de dependencias)

---

## 🏗️ Arquitectura del Proyecto

El proyecto sigue una **arquitectura en capas** profesional:
```
com.utn.productos/
├── model/                  # Entidades JPA
│   ├── Producto.java
│   └── Categoria.java
├── dto/                    # Data Transfer Objects
│   ├── ProductoDTO.java
│   ├── ProductoResponseDTO.java
│   └── ActualizarStockDTO.java
├── repository/             # Capa de persistencia
│   └── ProductoRepository.java
├── service/                # Lógica de negocio
│   └── ProductoService.java
├── controller/             # Controladores REST
│   └── ProductoController.java
├── exception/              # Manejo de excepciones
│   ├── ProductoNotFoundException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
└── ProductosApiApplication.java
```

---

## 🌐 Endpoints de la API

| Método | Ruta | Descripción | Código Respuesta |
|--------|------|-------------|------------------|
| **GET** | `/api/productos` | Listar todos los productos | 200 OK |
| **GET** | `/api/productos/{id}` | Obtener producto por ID | 200 OK, 404 Not Found |
| **GET** | `/api/productos/categoria/{categoria}` | Filtrar por categoría | 200 OK |
| **POST** | `/api/productos` | Crear nuevo producto | 201 Created, 400 Bad Request |
| **PUT** | `/api/productos/{id}` | Actualizar producto completo | 200 OK, 404 Not Found |
| **PATCH** | `/api/productos/{id}/stock` | Actualizar solo stock | 200 OK, 404 Not Found |
| **DELETE** | `/api/productos/{id}` | Eliminar producto | 204 No Content, 404 Not Found |

### Categorías Disponibles
- `ELECTRONICA`
- `ROPA`
- `ALIMENTOS`
- `HOGAR`
- `DEPORTES`

---

## 🚀 Instrucciones para Clonar y Ejecutar

### Prerrequisitos
- JDK 21 instalado
- Gradle (o usar el wrapper incluido)
- Navegador web (para acceder a Swagger UI y H2 Console)

### 1️⃣ Clonar el repositorio
```bash
git clone https://github.com/Santiagoherrerias02/productos-api.git
cd productos-api
```

### 2️⃣ Compilar el proyecto
```bash
# Windows
gradlew.bat build

# Linux/Mac
./gradlew build
```

### 3️⃣ Ejecutar la aplicación
```bash
# Windows
gradlew.bat bootRun

# Linux/Mac
./gradlew bootRun
```

### 4️⃣ Acceder a la aplicación

Una vez iniciada, verás un mensaje en consola con las URLs:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Consola H2**: http://localhost:8080/h2-console

---

## 📚 Documentación Interactiva con Swagger

Accede a **Swagger UI** en: `http://localhost:8080/swagger-ui.html`

Desde ahí puedes:
- ✅ Ver todos los endpoints documentados
- ✅ Probar cada operación directamente
- ✅ Ver los esquemas de los DTOs
- ✅ Analizar las respuestas posibles (200, 201, 400, 404)

---

## 🗄️ Acceso a la Base de Datos H2

Para ver los datos persistidos:

1. Accede a: `http://localhost:8080/h2-console`
2. Configura la conexión:
    - **JDBC URL**: `jdbc:h2:mem:productosdb`
    - **User Name**: `sa`
    - **Password**: *(dejar vacío)*
3. Click en **Connect**
4. Ejecuta queries SQL: `SELECT * FROM PRODUCTO;`

---

## 📸 Capturas de Pantalla

### 1. Swagger UI - Documentación Completa

![Swagger UI](screenshots/swagger-ui.png)

*Vista general de todos los endpoints documentados*

---

### 2. POST - Crear Producto (201 Created)

![POST Crear Producto](screenshots/post-crear-producto.png)

**Request Body:**
```json
{
  "nombre": "Laptop HP Pavilion",
  "descripcion": "Laptop con procesador Intel i5, 8GB RAM, 512GB SSD",
  "precio": 15999.99,
  "stock": 50,
  "categoria": "ELECTRONICA"
}
```

**Response (201):**
```json
{
  "id": 1,
  "nombre": "Laptop HP Pavilion",
  "descripcion": "Laptop con procesador Intel i5, 8GB RAM, 512GB SSD",
  "precio": 15999.99,
  "stock": 50,
  "categoria": "ELECTRONICA"
}
```

---

### 3. GET - Listar Todos los Productos (200 OK)

![GET Listar Productos](screenshots/get-listar-productos.png)

**Response:**
```json
[
  {
    "id": 1,
    "nombre": "Laptop HP Pavilion",
    "descripcion": "Laptop con procesador Intel i5",
    "precio": 15999.99,
    "stock": 50,
    "categoria": "ELECTRONICA"
  },
  {
    "id": 2,
    "nombre": "Remera Nike Deportiva",
    "descripcion": "Remera de algodón, talle L",
    "precio": 4500.00,
    "stock": 100,
    "categoria": "ROPA"
  }
]
```

---

### 4. GET - Producto No Encontrado (404 Not Found)

![GET 404 Error](screenshots/get-404-error.png)

**Request:** `GET /api/productos/999`

**Response (404):**
```json
{
  "timestamp": "2024-11-11T15:30:45",
  "status": 404,
  "error": "Not Found",
  "message": "No se encontró el producto con ID: 999",
  "path": "/api/productos/999"
}
```

---

### 5. POST - Error de Validación (400 Bad Request)

![POST Validación Error](screenshots/post-validacion-error.png)

**Request Body (inválido):**
```json
{
  "nombre": "",
  "precio": -100,
  "stock": -5
}
```

**Response (400):**
```json
{
  "timestamp": "2024-11-11T15:35:20",
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validación",
  "errors": {
    "nombre": "El nombre es obligatorio",
    "precio": "El precio debe ser mayor a 0",
    "stock": "El stock no puede ser negativo",
    "categoria": "La categoría es obligatoria"
  },
  "path": "/api/productos"
}
```

---

### 6. PUT - Actualizar Producto (200 OK)

![PUT Actualizar](screenshots/put-actualizar.png)

**Request:** `PUT /api/productos/1`

**Body:**
```json
{
  "nombre": "Laptop HP Pavilion ACTUALIZADA",
  "descripcion": "Nueva descripción actualizada",
  "precio": 16999.99,
  "stock": 45,
  "categoria": "ELECTRONICA"
}
```

---

### 7. PATCH - Actualizar Solo Stock (200 OK)

![PATCH Stock](screenshots/patch-actualizar-stock.png)

**Request:** `PATCH /api/productos/1/stock`

**Body:**
```json
{
  "stock": 100
}
```

---

### 8. DELETE - Eliminar Producto (204 No Content)

![DELETE Producto](screenshots/delete-producto.png)

**Request:** `DELETE /api/productos/1`

**Response:** `204 No Content` (sin body)

Luego al intentar obtenerlo: `GET /api/productos/1` → **404 Not Found**

---

### 9. Consola H2 - Datos Persistidos

![H2 Console](screenshots/h2-console.png)

**Query ejecutada:**
```sql
SELECT * FROM PRODUCTO;
```

**Resultado:** Tabla con todos los productos insertados

---

## 🧪 Pruebas Realizadas (Testing Completo)

### ✅ 1. Creación de Productos

- [x] Crear producto con todos los datos válidos → **201 Created**
- [x] Crear producto sin nombre → **400 Bad Request**
- [x] Crear producto con precio negativo → **400 Bad Request**
- [x] Crear producto con stock negativo → **400 Bad Request**
- [x] Crear 5 productos de diferentes categorías → **Exitoso**

### ✅ 2. Listado de Productos

- [x] Listar todos los productos → **200 OK** (retorna array)
- [x] Filtrar por categoría `ELECTRONICA` → **200 OK**
- [x] Filtrar por categoría `ROPA` → **200 OK**
- [x] Lista vacía al inicio → **200 OK** (array vacío)

### ✅ 3. Obtener Producto por ID

- [x] Obtener producto existente → **200 OK**
- [x] Obtener producto con ID inexistente → **404 Not Found**
- [x] Verificar estructura del ErrorResponse → **Correcto**

### ✅ 4. Actualización de Productos

- [x] Actualizar producto completo con PUT → **200 OK**
- [x] Actualizar solo stock con PATCH → **200 OK**
- [x] Actualizar producto inexistente → **404 Not Found**
- [x] Actualizar con datos inválidos → **400 Bad Request**

### ✅ 5. Eliminación de Productos

- [x] Eliminar producto existente → **204 No Content**
- [x] Verificar que desapareció de la BD → **404 al consultarlo**
- [x] Eliminar producto inexistente → **404 Not Found**

### ✅ 6. Validaciones

- [x] Nombre vacío → Error detallado
- [x] Nombre menor a 3 caracteres → Error
- [x] Descripción mayor a 500 caracteres → Error
- [x] Precio nulo → Error
- [x] Precio menor a 0.01 → Error
- [x] Stock nulo → Error
- [x] Stock negativo → Error
- [x] Categoría nula → Error

### ✅ 7. Persistencia en H2

- [x] Datos se guardan correctamente en H2
- [x] Tabla `PRODUCTO` creada automáticamente
- [x] Enum `CATEGORIA` almacenado como STRING
- [x] IDs autogenerados correctamente

---

## 💡 Conceptos Clave Aplicados

### 1. **API REST**
- Comunicación stateless mediante HTTP
- Uso correcto de métodos HTTP (GET, POST, PUT, PATCH, DELETE)
- Códigos de estado apropiados (200, 201, 204, 400, 404, 500)
- Endpoints RESTful siguiendo convenciones

### 2. **Arquitectura en Capas**
- **Controller**: Maneja peticiones HTTP y respuestas
- **Service**: Contiene lógica de negocio
- **Repository**: Abstracción de persistencia
- **DTOs**: Desacoplan presentación del modelo de dominio

### 3. **Spring Data JPA**
- Abstracción sobre JPA/Hibernate
- Repositorios con métodos automáticos (save, findById, findAll, delete)
- Queries personalizadas por convención (`findByCategoria`)
- Transacciones con `@Transactional`

### 4. **Validación con Bean Validation**
- Validaciones declarativas con anotaciones
- `@NotNull`, `@NotBlank`, `@Size`, `@Min`, `@DecimalMin`
- Activación con `@Valid` en el controller
- Mensajes personalizados de error

### 5. **Manejo Global de Excepciones**
- `@ControllerAdvice` para capturar excepciones
- `@ExceptionHandler` para cada tipo de error
- Respuestas consistentes con `ErrorResponse`
- Separación de errores (404, 400, 500)

### 6. **DTOs (Data Transfer Objects)**
- Separación entre modelo interno y API pública
- `ProductoDTO` para entrada (con validaciones)
- `ProductoResponseDTO` para salida (con ID)
- `ActualizarStockDTO` para operaciones específicas

### 7. **Documentación con Swagger/OpenAPI**
- Documentación interactiva automática
- Anotaciones `@Tag`, `@Operation`, `@ApiResponse`
- Esquemas con `@Schema` en DTOs
- Interfaz visual para testing

### 8. **Base de Datos H2**
- BD en memoria para desarrollo/testing
- Consola web para inspección de datos
- DDL automático con `ddl-auto=create-drop`
- SQL formateado y visible en logs

---

## 🎓 Aprendizajes Clave

### ✅ **De Aplicación de Consola a API REST**
Comprendí la diferencia fundamental entre:
- **Antes**: Aplicación que corre y termina (`CommandLineRunner`)
- **Ahora**: Servidor web que escucha peticiones HTTP continuamente

### ✅ **Persistencia Real vs. En Memoria**
- **Antes**: Lista en memoria que se pierde al cerrar
- **Ahora**: Base de datos que persiste entre peticiones

### ✅ **DTOs para Desacoplamiento**
Entendí por qué separar:
- Lo que recibo (ProductoDTO con validaciones)
- Lo que guardo internamente (Producto con @Entity)
- Lo que devuelvo (ProductoResponseDTO sin exponer implementación)

### ✅ **Validaciones Declarativas**
Aprendí que es mejor declarar reglas con anotaciones que escribir `if` manualmente:
```java
@NotBlank // Mejor que: if (nombre == null || nombre.isEmpty())
@Min(0)   // Mejor que: if (precio < 0)
```

### ✅ **Manejo Profesional de Errores**
Un sistema profesional no deja que las excepciones lleguen al usuario. `@ControllerAdvice` centraliza el manejo y retorna respuestas estructuradas.

### ✅ **Spring Data JPA es Magia (Controlada)**
No necesito escribir SQL manualmente. Spring genera las queries automáticamente:
```java
List<Producto> findByCategoria(Categoria categoria);
// Spring traduce esto a: SELECT * FROM producto WHERE categoria = ?
```

### ✅ **Documentación es Parte del Código**
Swagger no es "extra", es parte esencial. Con anotaciones simples, genero documentación profesional que además sirve para testing.

### ✅ **Transacciones Importan**
`@Transactional` asegura que operaciones de BD sean atómicas (todo o nada). Si algo falla, se hace rollback automáticamente.

---

## 🔧 Decisiones de Diseño

### ¿Por qué usar DTOs?
Para **desacoplar** la API pública del modelo interno. Si mañana cambio la estructura de `Producto`, no rompo contratos con clientes de la API.

### ¿Por qué H2 en memoria?
Para **desarrollo rápido** y **testing**. En producción usaríamos PostgreSQL/MySQL, pero H2 permite iterar sin configurar nada.

### ¿Por qué validar en DTOs y no en Entidades?
Las validaciones son **reglas de negocio de entrada**, no restricciones de modelo. Un producto en BD puede tener estados intermedios que la API no acepta.

### ¿Por qué ResponseEntity en vez de retornar directamente?
Para **controlar códigos HTTP**. REST no es solo JSON, también son códigos de estado semánticos (201 Created, 204 No Content).

---

## 📚 Recursos Utilizados

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Bean Validation Specification](https://beanvalidation.org/2.0/spec/)
- [Springdoc OpenAPI](https://springdoc.org/)
- [H2 Database](https://www.h2database.com/)

---

## 🚀 Próximos Pasos (Mejoras Futuras)

- [ ] Agregar paginación en listados (`Pageable`)
- [ ] Implementar búsqueda por nombre (query con LIKE)
- [ ] Agregar filtros combinados (precio, stock mínimo)
- [ ] Implementar tests unitarios con JUnit y Mockito
- [ ] Conectar a base de datos real (PostgreSQL)
- [ ] Agregar autenticación con Spring Security
- [ ] Implementar caché con Redis
- [ ] Dockerizar la aplicación

---

## 👤 Información del Estudiante

- **Nombre**: Santiago Herrerias
- **Legajo**: 50953
- **Materia**: Desarrollo de Software
- **Carrera**: Ingenieria en Sistemas de Información
- **Universidad**: UTN FRM (Universidad Tecnológica Nacional - Facultad Regional Mendoza)

---

## 📞 Contacto

- **GitHub**: [Santiagoherrerias02](https://github.com/Santiagoherrerias02)
- **Email**: santiago.herrerias.utn@gmail.com

---

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos para la UTN FRM.