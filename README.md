# 📝 ToDo List API

Una API REST sencilla para gestionar tareas desarrollada con **Spring Boot**. Permite crear, listar, filtrar y marcar tareas como completadas, con soporte para fechas límite.

## 🚀 Características

- ✅ Crear nuevas tareas con título y fecha límite opcional
- 📋 Listar todas las tareas
- 🔍 Filtrar tareas por estado (completadas/pendientes)
- ✔️ Marcar tareas como completadas
- 📅 Validación de fechas (no permite fechas pasadas)
- 🚫 Prevención de tareas duplicadas
- 🧪 Tests unitarios y de integración

## 🛠️ Tecnologías Utilizadas

- **Java 11+**
- **Spring Boot 2.7+**
- **Spring Web**
- **Jackson** (para serialización JSON)
- **JUnit 5** (testing)
- **Mockito** (mocking en tests)
- **Maven** (gestión de dependencias)

## 📋 Requisitos Previos

- Java 11 o superior
- Maven 3.6+
- IDE recomendado: IntelliJ IDEA, Eclipse o VS Code

## ⚡ Instalación y Ejecución

### 1. Clonar el repositorio
```bash
git clone https://github.com/tu-usuario/todolist-api.git
cd todolist-api
```

### 2. Compilar el proyecto
```bash
mvn clean compile
```

### 3. Ejecutar los tests
```bash
mvn test
```

### 4. Ejecutar la aplicación
```bash
mvn spring-boot:run
```

La aplicación se ejecutará en `http://localhost:8080`

## 📡 API Endpoints

### 📝 Crear Nueva Tarea
```http
POST /tasks
Content-Type: application/json

{
  "title": "Comprar pa",
  "lDate": "2025-12-31"
}
```

**Respuesta:**
```json
{
  "id": 1,
  "title": "Comprar pa",
  "completed": false,
  "lDate": "2025-12-31"
}
```

### 📋 Listar Todas las Tareas
```http
GET /tasks
```

**Respuesta:**
```json
[
  {
    "id": 1,
    "title": "Comprar pa",
    "completed": false,
    "lDate": "2025-12-31"
  },
  {
    "id": 2,
    "title": "Estudiar Spring Boot",
    "completed": true,
    "lDate": null
  }
]
```

### 🔍 Filtrar Tareas por Estado

**Tareas completadas:**
```http
GET /tasks?completed=true
```

**Tareas pendientes:**
```http
GET /tasks?completed=false
```

### ✅ Marcar Tarea como Completada
```http
PUT /tasks/1/complete
```

**Respuesta:**
```json
{
  "id": 1,
  "title": "Comprar pa",
  "completed": true,
  "lDate": "2025-12-31"
}
```

## 🧪 Testing

### Ejecutar todos los tests
```bash
mvn test
```

### Ejecutar tests específicos
```bash
# Solo tests del servicio
mvn test -Dtest=TaskServiceTest

# Solo tests del controlador
mvn test -Dtest=TaskControllerTest
```

### Cobertura de Tests
- **TaskServiceTest**: Tests unitarios de la lógica de negocio
- **TaskControllerTest**: Tests de integración de los endpoints REST

## 🏗️ Estructura del Proyecto

```
src/
├── main/
│   └── java/
│       └── com/example/todolist/
│           ├── Task.java                    # Modelo de datos
│           ├── TaskController.java          # Controlador REST
│           ├── TaskService.java            # Lógica de negocio
│           ├── TaskRepository.java         # Acceso a datos
│           └── ToDoListApplication.java    # Clase principal
└── test/
    └── java/
        └── com/example/todolist/
            ├── TaskServiceTest.java        # Tests unitarios
            └── TaskControllerTest.java     # Tests de integración
```

## 📊 Ejemplos de Uso con curl

### Crear una tarea
```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Aprender Spring Boot","lDate":"2025-12-31"}'
```

### Listar todas las tareas
```bash
curl http://localhost:8080/tasks
```

### Filtrar tareas pendientes
```bash
curl "http://localhost:8080/tasks?completed=false"
```

### Completar una tarea
```bash
curl -X PUT http://localhost:8080/tasks/1/complete
```

## ⚠️ Validaciones

- **Título obligatorio**: No se puede crear una tarea sin título
- **No duplicados**: No se permiten tareas con el mismo título
- **Fechas válidas**: La fecha límite no puede ser anterior a hoy
- **Tarea existente**: Solo se pueden completar tareas que existen

## 🤝 Contribuir

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -m 'Añadir nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

## 📝 Posibles Mejoras Futuras

- [ ] Persistencia en base de datos (H2, MySQL, PostgreSQL)
- [ ] Autenticación y autorización
- [ ] Paginación de resultados
- [ ] API para editar tareas existentes
- [ ] API para eliminar tareas
- [ ] Notificaciones por fechas límite próximas
- [ ] Categorías o etiquetas para las tareas
- [ ] Documentación con Swagger/OpenAPI

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 👨‍💻 Autor

Desarrollado como proyecto educativo para aprender Spring Boot y APIs REST.