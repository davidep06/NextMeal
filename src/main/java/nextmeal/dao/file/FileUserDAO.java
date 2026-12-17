package nextmeal.dao.file;

import com.google.gson.*;
import nextmeal.dao.UserDAO;
import nextmeal.exception.DAOException;
import nextmeal.model.User;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class FileUserDAO implements UserDAO {

    private static final Path FILE = Path.of("data", "users.json");
    private final Map<String, User> users = new HashMap<>();

    public FileUserDAO() throws DAOException {

        try {

            String json = Files.readString(FILE);
            JsonArray array = JsonParser.parseString(json).getAsJsonArray();
            for (JsonElement element : array) {
                JsonObject user = element.getAsJsonObject();
                String username = user.get("username").getAsString();
                String password = user.get("password").getAsString();
                users.put(username, new User(username, password));
            }

        } catch (IOException e) {
            throw new DAOException("Cannot read the users file", e);
        } catch (JsonParseException | IllegalStateException e) {
            throw new DAOException("The users file is not valid", e);
        }

    }

    @Override
    public User findByUsername(String username) {
        return users.get(username);
    }

}
