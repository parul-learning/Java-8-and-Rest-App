package learning.session.java8andrestapp.restapp.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Setter
@Getter
public class User
{
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String password;
    private LocalDate dateOfBirth;
    private LocalDate dateOfJoining;
    private Integer userId;
}
