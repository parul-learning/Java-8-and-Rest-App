package learning.session.java8andrestapp.restapp.db;

import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Component
public class InMemoryDb<T,R>
{
    private final Map<T, R> db = new HashMap<>();

    public R get(T key) {
        return db.get(key);
    }

    public void put(T key, R value) {
        db.put(key, value);
    }

    public void remove(T key) {
        db.remove(key);
    }

    public boolean containsKey(T key) {
        return db.containsKey(key);
    }

    public int size() {
        return db.size();
    }

    public Collection<R> values()
    {
        return db.values();
    }
}
