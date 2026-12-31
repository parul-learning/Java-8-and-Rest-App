package learning.session.java8andrestapp.restapp.repository;

import learning.session.java8andrestapp.restapp.db.InMemoryDb;
import learning.session.java8andrestapp.restapp.db.Tables;
import learning.session.java8andrestapp.restapp.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Random;

@Component
public class UserRepository
{

    private InMemoryDb<Integer, User> users;
    public UserRepository(Tables tables) {
        this.users = tables.getUsers();
    }

    public User getUserById(int userId)
    {
        return users.get(userId);
    }

    public User getUserByUserName(String userName)
    {
        return users.values().stream()
                .filter(user -> user.getUserName().equalsIgnoreCase(userName))
                .findFirst()
                .orElse(null);
    }

    public User findById(Integer userId)
    {
        return users.get(userId);
    }

    public User getUserByEmail(String email)
    {
        return users.values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    public User save(User user)
    {
        if (Objects.nonNull(user.getUserId()))
            user.setUserId(randomBookId());
        users.put(user.getUserId(), user);
        return user;
    }

    public List<User> findAll()
    {
        return users.values().stream().toList();
    }

    private int randomBookId()
    {
        Random random = new Random();
        random.setSeed(System.currentTimeMillis());
        return Math.abs(random.nextInt());
    }
}
