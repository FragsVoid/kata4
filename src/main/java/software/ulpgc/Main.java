package software.ulpgc;

import io.javalin.Javalin;
import software.ulpgc.application.ports.BookRepository;
import software.ulpgc.application.usecases.CreateBookUseCase;
import software.ulpgc.application.usecases.GetBookUseCase;
import software.ulpgc.application.usecases.ListBooksUseCase;
import software.ulpgc.infrastructure.InMemoryBookRepository;
import software.ulpgc.infrastructure.endpoints.CreateBookEndPoint;
import software.ulpgc.infrastructure.endpoints.GetBookEndPoint;
import software.ulpgc.infrastructure.endpoints.ListBooksEndPoint;

public class Main {

    private static final int PORT = 8080;

    static void main() {
        BookRepository repository = new InMemoryBookRepository();
        ListBooksUseCase listBooks = new ListBooksUseCase(repository);
        GetBookUseCase getBook = new GetBookUseCase(repository);
        CreateBookUseCase createBook = new CreateBookUseCase(repository);

        createBook.execute("Dune", "Frank Herbert", 1965);
        createBook.execute("1984", "George Orwell", 1949);
        createBook.execute("El Quijote", "Miguel de Cervantes", 1605);

        Javalin.create(config -> {
            config.routes.get("/books", new ListBooksEndPoint(listBooks));
            config.routes.get("/books/{id}", new GetBookEndPoint(getBook));
            config.routes.post("/books", new CreateBookEndPoint(createBook));
        }).start(PORT);
    }
}