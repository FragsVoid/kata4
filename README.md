# Kata 4 - Servicio web con Javalin

Ingeniería de Software 2 (ULPGC)

Vídeo: https://youtu.be/85K-o-W899g

## Objetivo

Hacer un pequeño servicio web REST con Javalin que gestione libros. Los datos se guardan en
memoria y las respuestas se devuelven en JSON con Gson.

## Cómo ejecutarlo

Requisitos: JDK 25 y Maven. Dependencias: Javalin 7.2.4, Gson 2.15.0 y JUnit 5 (solo para tests).

Desde IntelliJ se ejecuta `Main` con `Shift+F10` y el servidor arranca en `http://localhost:8080`
con tres libros de ejemplo. Los tests se lanzan con clic derecho en `src/test/java` → Run 'All Tests'.

Como todo está en memoria, al reiniciar el servidor se pierden los libros creados.

## Rutas

| Método | Ruta | Respuesta |
|--------|------|-----------|
| GET | `/books` | 200 con la lista de libros |
| GET | `/books/{id}` | 200 con el libro, 404 si no existe, 400 si el id no es un número |
| POST | `/books` | 201 con el libro creado, 400 si los datos no son válidos |

Ejemplo de libro:

```json
{"id": 2, "title": "Cien años de soledad", "author": "Gabriel García Márquez", "year": 1967}
```

Los errores se devuelven así:

```json
{"error": "Book with id 99 does not exist"}
```

Para probarlo desde PowerShell (hay que usar `curl.exe`, porque `curl` es un alias de
`Invoke-WebRequest`):

```
curl.exe -s -i http://localhost:8080/books
curl.exe -s -i http://localhost:8080/books/2
curl.exe -s -i -X POST http://localhost:8080/books -d '{\"title\":\"Neuromante\",\"author\":\"Gibson\",\"year\":1984}'
```

## Clases

- `domain/Book`: record con `id`, `title`, `author` y `year`.
- `application/ports/BookRepository`: interfaz con `findAll()`, `findById(id)` y `save(...)`.
- `application/usecases`: `ListBooksUseCase`, `GetBookUseCase` y `CreateBookUseCase`. No saben
  nada de Javalin ni de Gson. `CreateBookUseCase` valida que haya título y autor y que el año sea
  correcto.
- `infrastructure/InMemoryBookRepository`: guarda los libros en un `HashMap` y asigna el id.
- `infrastructure/endpoints`: un endpoint por ruta. Leen la petición, llaman al caso de uso y
  traducen las excepciones a códigos HTTP. `JsonResponse` se encarga de escribir el JSON.
- `Main`: crea el repositorio y los casos de uso, añade los libros de ejemplo y registra las rutas.

## Repeticiones

Cada repetición está en su rama (`develop-rep1`, `develop-rep2`, `develop-rep3`), con merge a
`develop` y después a `master`:

1. Servicio completo con las tres rutas y los tests de los casos de uso.
2. Mismo código desde cero, cambiando los libros de ejemplo.
3. Nueva regla al crear: el año no puede ser posterior al actual (hecha en el vídeo).

## Comprobaciones

`BookUseCasesTest` prueba los casos de uso con el repositorio en memoria: listar, buscar por id,
buscar un id que no existe, crear un libro con el siguiente id, crear sin título y crear con un
año no válido.

También lo probé a mano con curl:

| Petición | Respuesta |
|----------|-----------|
| `GET /books/99` | 404 `Book with id 99 does not exist` |
| `GET /books/abc` | 400 `Id must be a number` |
| `POST` sin título | 400 `Title is required` |
| `POST` con año -3 | 400 `Year must be a positive number` |
| `POST` con año 3000 | 400 `Year must be greater than or equal to now` |
| `POST` con un cuerpo que no es JSON | 400 `Body is not valid JSON` |
| `POST` sin cuerpo | 400 `Body is required` |
