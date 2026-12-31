package learning.session.java8andrestapp.restapp;

import learning.session.java8andrestapp.restapp.entity.Book;
import learning.session.java8andrestapp.restapp.repository.BookRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/learning/api/books")
public class BookController
{
    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public ResponseEntity<Book> getBookById(@RequestParam("bookId") Integer bookId)
    {
        return ResponseEntity.ok(bookRepository.getBookById(bookId));
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book)
    {
        return ResponseEntity.ok(bookRepository.save(book));
    }
}
