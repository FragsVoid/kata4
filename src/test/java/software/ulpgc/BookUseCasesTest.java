package software.ulpgc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import software.ulpgc.application.ports.BookRepository;
import software.ulpgc.application.usecases.CreateBookUseCase;
import software.ulpgc.application.usecases.GetBookUseCase;
import software.ulpgc.application.usecases.ListBooksUseCase;
import software.ulpgc.domain.Book;
import software.ulpgc.infrastructure.InMemoryBookRepository;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookUseCasesTest {

    private BookRepository repository;
    private CreateBookUseCase createBook;

    @BeforeEach
    void setUp() {
        repository = new InMemoryBookRepository();
        createBook = new CreateBookUseCase(repository);
        createBook.execute("Dune", "Frank Herbert", 1965);
    }

    @Test
    void listReturnsAllBooks() {
        List<Book> books = new ListBooksUseCase(repository).execute();

        assertEquals(List.of(new Book(1, "Dune", "Frank Herbert", 1965)), books);
    }

    @Test
    void getReturnsTheBookWithThatId() {
        Book book = new GetBookUseCase(repository).execute(1);

        assertEquals("Dune", book.title());
    }

    @Test
    void getUnknownIdFails() {
        NoSuchElementException e = assertThrows(NoSuchElementException.class,
                () -> new GetBookUseCase(repository).execute(99));

        assertEquals("Book with id 99 does not exist", e.getMessage());
    }

    @Test
    void createAssignsNextIdAndStoresTheBook() {
        Book book = createBook.execute("1984", "George Orwell", 1949);

        assertEquals(2, book.id());
        assertEquals(2, repository.findAll().size());
    }

    @Test
    void createWithoutTitleFails() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> createBook.execute(" ", "George Orwell", 1949));

        assertEquals("Title is required", e.getMessage());
    }

    @Test
    void createWithInvalidYearFails() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> createBook.execute("1984", "George Orwell", -5));

        assertEquals("Year must be a positive number", e.getMessage());
    }
}