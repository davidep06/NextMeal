package nextmeal.dao;

import nextmeal.model.User;

public interface UserDAO {

    public User findByUsername(String username);

}
