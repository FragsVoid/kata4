package software.ulpgc.application.usecases;

import software.ulpgc.application.ports.BookRepository;
import software.ulpgc.domain.Book;

public class CreateBookUseCase {

    private final BookRepository repository;

    public CreateBookUseCase(BookRepository repository) {
        this.repository = repository;
    }

    public Book execute(String title, String author, Integer year) {
        return repository.save(title, author, year);
    }
}
