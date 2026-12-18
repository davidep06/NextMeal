package nextmeal.dao.db;

import nextmeal.exception.DAOException;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbConnection {

    private Connection connection;

    private DbConnection() {
    }

    private static class Holder {
        private static final DbConnection INSTANCE = new DbConnection();
    }

    public static DbConnection getInstance() {
        return DbConnection.Holder.INSTANCE;
    }

    public synchronized Connection getConnection() throws DAOException {

        try {

            if (connection == null || connection.isClosed()) {

                Properties properties = new Properties();
                try (Reader reader = Files.newBufferedReader(Path.of("db.properties"))) {
                    properties.load(reader);
                }

                String url = properties.getProperty("db.url");
                String user = properties.getProperty("db.user");
                String password = properties.getProperty("db.password");

                if (url == null || user == null || password == null) {
                    throw new DAOException("Missing values in db.properties");
                }
                connection = DriverManager.getConnection(url, user, password);
            }

        } catch (IOException e) {
            throw new DAOException("Cannot read db.properties", e);
        } catch (SQLException e) {
            throw new DAOException("Cannot connect to the database", e);
        }

        return connection;

    }

}
