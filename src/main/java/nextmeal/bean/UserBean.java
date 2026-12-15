package nextmeal.bean;

import nextmeal.exception.InvalidInputException;

public class UserBean {

    private final String username;
    private final String password;

    public UserBean(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void validate() throws InvalidInputException {

        if(this.username == null || this.username.isBlank()) {
            throw new InvalidInputException("User name is required");
        }

        if(this.password == null || this.password.isBlank()) {
            throw new InvalidInputException("Password is required");
        }

    }

}
