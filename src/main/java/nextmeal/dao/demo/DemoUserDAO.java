package nextmeal.dao.demo;

import nextmeal.dao.UserDAO;
import nextmeal.model.User;

import java.util.HashMap;
import java.util.Map;

public class DemoUserDAO implements UserDAO {

    private final Map<String, User> users = new HashMap<>();

    public DemoUserDAO() {
        users.put("User1", new User("User1", "pass1"));
        users.put("User2", new User("User2", "pass2"));
        users.put("User3", new User("User3", "pass3"));
        users.put("User4", new User("User4", "pass4"));
        users.put("User5", new User("User5", "pass5"));
    }

    @Override
    public User findByUsername(String username) {
        return users.get(username);
    }

}
