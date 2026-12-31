package learning.session.java8andrestapp.restapp.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Book
{
    private Integer bookId;
    private String title;
    private String author;
    private List<String> isbns;
    private String publisher;
    private String topic;
    private int totalCopies;
    private int issuedCopies;

    public boolean isAvailable()
    {
        return (totalCopies - issuedCopies) > 0;
    }

    public void issueBook()
    {
        if (isAvailable())
        {
            issuedCopies--;
        }
        else
            throw new RuntimeException("Book is not available");
    }

    public void returnBook()
    {
        if (issuedCopies != totalCopies)
        {
            issuedCopies++;
        }
        else
            throw new RuntimeException("Book is not issued");
    }
}
