package learning.session.java8andrestapp.restapp.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;
@AllArgsConstructor
@Getter
public class BookIssueRecord
{
    private User user;
    private List<Book> books;
    private LocalDate issueDate;
    private LocalDate returnDate;
}
