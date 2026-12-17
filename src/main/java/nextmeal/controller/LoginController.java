package nextmeal.controller;

import nextmeal.bean.UserBean;
import nextmeal.dao.UserDAO;
import nextmeal.exception.DAOException;
import nextmeal.exception.InvalidInputException;
import nextmeal.exception.LoginFailedException;
import nextmeal.model.User;

public class LoginController {

    private final UserDAO userDAO;

    public LoginController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public void login(UserBean userBean) throws InvalidInputException, LoginFailedException, DAOException {

        userBean.validate();
        User user = userDAO.findByUsername(userBean.getUsername());
        if (user == null || !user.checkPassword(userBean.getPassword())) {
            throw new LoginFailedException("Invalid credentials");
        }

    }

}
