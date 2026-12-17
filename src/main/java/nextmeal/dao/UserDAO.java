package nextmeal.dao;

import nextmeal.exception.DAOException;
import nextmeal.model.User;

public interface UserDAO {

    public User findByUsername(String username) throws DAOException;

}
