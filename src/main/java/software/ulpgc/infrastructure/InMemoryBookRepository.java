package software.ulpgc.infrastructure;

import software.ulpgc.application.ports.BookRepository;
import software.ulpgc.domain.Book;

import java.util.*;

public class InMemoryBookRepository implements BookRepository {

    private final Map<Integer, Book> books = new HashMap<>();
    private int nextId = 1;

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    @Override
    public Optional<Book> findById(int id) {
        return Optional.ofNullable(books.get(id));
    }

    @Override
    public Book save(String title, String author, int year) {
        Book book = new Book(nextId++, title, author, year);
        books.put(book.id(), book);
        return book;
    }
}
