package nextmeal.dao.db;

import nextmeal.dao.UserDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.User;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DbUserDAO implements UserDAO {

    @Override
    public User findByUsername(String username) throws DAOException {

        String query = "SELECT username, password FROM users WHERE username = ?";

        try (PreparedStatement stm = DbConnection.getInstance().getConnection().prepareStatement(query)) {

            stm.setString(1, username);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("username"), rs.getString("password"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DAOException("Cannot read the user from the database", e);
        }

    }

}
