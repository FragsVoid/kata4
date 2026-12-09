package software.ulpgc.application.usecases;

import software.ulpgc.application.ports.BookRepository;
import software.ulpgc.domain.Book;

import java.util.NoSuchElementException;

public class GetBookUseCase {

    private final BookRepository repository;

    public GetBookUseCase(BookRepository repository) {
        this.repository = repository;
    }

    public Book execute(int id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Book with id " + id + " does not exist"));
    }
}
