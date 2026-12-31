package learning.session.java8andrestapp.restapp.repository;

import learning.session.java8andrestapp.restapp.db.InMemoryDb;
import learning.session.java8andrestapp.restapp.db.Tables;
import learning.session.java8andrestapp.restapp.entity.Book;
import learning.session.java8andrestapp.restapp.entity.BookIssueRecord;
import learning.session.java8andrestapp.restapp.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class BookIssuedRepository
{
    private InMemoryDb<Integer, BookIssueRecord> bookIssuedRecords;
    private BookRepository bookRepository;
    private UserRepository userRepository;

    public BookIssuedRepository(Tables tables, BookRepository bookRepository, UserRepository userRepository)
    {
        this.bookIssuedRecords = tables.getBookIssueRecords();
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }


    public void issueBook(Integer userId, Integer bookId)
    {
        User user = userRepository.getUserById(userId);
        Book book = bookRepository.getBookById(bookId);
        book.issueBook();
        BookIssueRecord record = bookIssuedRecords.get(userId);
        if (Objects.isNull(record))
        {
            ArrayList<Book> books = new ArrayList<>();
            books.add(book);
            bookIssuedRecords.put(userId, new BookIssueRecord(user, books, LocalDate.now(), null));
        }
        else
        {
            record.getBooks().add(book);
        }
    }

    public void returnBook(Integer userId,Integer bookId)
    {
        BookIssueRecord record = bookIssuedRecords.get(userId);
        if (Objects.nonNull(record))
        {
            record.getBooks().removeIf(book -> book.getBookId() == bookId);
        }
        else
            throw new RuntimeException("Book not issued");
    }

    public List<Book> getAllIssuedBooks(Integer userId)
    {
        BookIssueRecord record = bookIssuedRecords.get(userId);
        if (Objects.nonNull(record))
            return record.getBooks();
        else
            throw new RuntimeException("No books issued");
    }



}
