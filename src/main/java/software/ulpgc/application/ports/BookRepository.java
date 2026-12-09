package software.ulpgc.application.ports;

import software.ulpgc.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findById(int id);

    Book save(String title, String author, int year);
}
