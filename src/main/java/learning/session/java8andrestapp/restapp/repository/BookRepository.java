package learning.session.java8andrestapp.restapp.repository;

import learning.session.java8andrestapp.restapp.db.InMemoryDb;
import learning.session.java8andrestapp.restapp.db.Tables;
import learning.session.java8andrestapp.restapp.entity.Book;
import org.springframework.stereotype.Component;
import java.util.Random;


@Component
public class BookRepository
{

    InMemoryDb<Integer, Book> books;

    public BookRepository(Tables tables) {

        this.books = tables.getBooks();
    }

    public Book save(Book book)
    {

        if (books.containsKey(book.getBookId()))
        {
            book = books.get(book.getBookId());
            book.setTotalCopies(book.getTotalCopies() + 1);
            book.getIsbns().addAll(book.getIsbns());
        }
        else {
            int randomBookId = randomBookId();
            book.setBookId(randomBookId);
            books.put(book.getBookId(), book);
        }
        return book;
    }


    public Book getBookById(int bookId)
    {
        return books.get(bookId);
    }

    public Book getBookByTitle(String title)
    {
        return books.values().stream()
                .filter(book -> book.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }





    private int randomBookId()
    {
        Random random = new Random();
        random.setSeed(System.currentTimeMillis());
        return Math.abs(random.nextInt());
    }


}
