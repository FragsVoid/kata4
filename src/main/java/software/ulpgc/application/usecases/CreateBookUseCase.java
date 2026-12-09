package software.ulpgc.application.usecases;

import software.ulpgc.application.ports.BookRepository;
import software.ulpgc.domain.Book;

public class CreateBookUseCase {

    private final BookRepository repository;

    public CreateBookUseCase(BookRepository repository) {
        this.repository = repository;
    }

    public Book execute(String title, String author, Integer year) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author is required");
        }
        if (year == null || year <= 0) {
            throw new IllegalArgumentException("Year must be a positive number");
        }
        return repository.save(title.trim(), author.trim(), year);
    }
}
