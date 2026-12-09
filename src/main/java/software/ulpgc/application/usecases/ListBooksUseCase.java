package software.ulpgc.application.usecases;

import software.ulpgc.application.ports.BookRepository;
import software.ulpgc.domain.Book;

import java.util.List;

public class ListBooksUseCase {
    private final BookRepository repository;

    public ListBooksUseCase(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> execute() {
        return repository.findAll();
    }
}
