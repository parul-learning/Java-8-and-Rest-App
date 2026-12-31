package learning.session.java8andrestapp.restapp.db;

import learning.session.java8andrestapp.restapp.entity.Book;
import learning.session.java8andrestapp.restapp.entity.BookIssueRecord;
import learning.session.java8andrestapp.restapp.entity.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
public class Tables
{
    private InMemoryDb<Integer, User> users;
    private InMemoryDb<Integer, Book> books;
    private InMemoryDb<Integer, BookIssueRecord> bookIssueRecords;

    private Tables()
    {
        users=new InMemoryDb<>();
        books=new InMemoryDb<>();
        bookIssueRecords=new InMemoryDb<>();
    }
}
