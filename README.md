# ToDoList API

Una aplicació senzilla de llista de tasques desenvolupada amb Spring Boot i Java.

## Descripció

Aquesta aplicació permet gestionar tasques amb les següents funcionalitats:
- Crear tasques noves
- Llistar totes les tasques
- Filtrar tasques per estat (completades o pendents)
- Marcar tasques com a completades
- Assignar dates límit opcionals

## Requisits

- Java 11 o superior
- Maven 3.6 o superior

## Instal·lació i Execució

### 1. Clonar o descarregar el projecte
```bash
git clone [url-del-repositori]
cd todolist
```

### 2. Compilar l'aplicació
```bash
mvn clean compile
```

### 3. Executar els tests
```bash
mvn test
```

### 4. Executar l'aplicació
```bash
mvn spring-boot:run
```

L'aplicació s'executarà a `http://localhost:8080`

## Endpoints de l'API

### Crear una tasca
```
POST /tasks
Content-Type: application/json

{
  "title": "Comprar pa",
  "dueDate": "2025-12-31"
}
```

### Obtenir totes les tasques
```
GET /tasks
```

### Obtenir tasques completades
```
GET /tasks/completed
```

### Obtenir tasques pendents
```
GET /tasks/pending
```

### Completar una tasca
```
PUT /tasks/{id}/complete
```

## Estructura del Projecte

```
src/main/java/com/example/todolist/
├── ToDoListApplication.java    # Classe principal
├── Task.java                   # Model de dades
├── TaskController.java         # Controlador REST
├── TaskService.java           # Lògica de negoci
└── TaskRepository.java        # Accés a dades

src/test/java/com/example/todolist/
├── TaskServiceTest.java       # Tests unitaris del servei
├── TaskControllerTest.java    # Tests del controlador
└── ToDoListApplicationTests.java # Test d'integració
```

## Notes Tècniques

- L'aplicació utilitza emmagatzematge en memòria (HashMap)
- Les dades es perden quan es reinicia l'aplicació
- Els IDs de les tasques es generen automàticament
- No es permeten títols duplicats
- Les dates límit no poden ser anteriors a avui

## Testing

Per executar només tests específics:

```bash
# Tests unitaris del servei
mvn test -Dtest=TaskServiceTest

# Tests del controlador
mvn test -Dtest=TaskControllerTest

# Tots els tests
mvn test
```