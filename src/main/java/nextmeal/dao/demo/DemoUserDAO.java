package nextmeal.dao.demo;

import nextmeal.dao.UserDAO;
import nextmeal.model.User;

import java.util.HashMap;
import java.util.Map;

public class DemoUserDAO implements UserDAO {

    private final Map<String, User> users = new HashMap<>();

    public DemoUserDAO() {
        users.put("Davide", new User("Davide", "1234"));
        users.put("Stefano", new User("Stefano", "abcd"));
    }

    @Override
    public User findByUsername(String username) {
        return users.get(username);
    }

}
