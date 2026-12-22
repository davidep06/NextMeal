package nextmeal.view.cli;

import nextmeal.bean.UserBean;
import nextmeal.controller.LoginController;
import nextmeal.exception.DAOException;
import nextmeal.exception.InvalidInputException;
import nextmeal.exception.LoginFailedException;

import java.util.Scanner;

public class LoginCLI {

    private final Scanner scanner;
    private final LoginController controller;

    public LoginCLI(Scanner scanner, LoginController controller) {
        this.scanner = scanner;
        this.controller = controller;
    }

    public boolean run()  {

        while(true) {

            System.out.println("Username (0 to exit):");
            String username = scanner.nextLine().trim();
            if (username.equals("0")) {
                return false;
            }

            System.out.println("Password:");
            String password = scanner.nextLine();

            UserBean credentials = new UserBean(username, password);
            try {
                controller.login(credentials);
                return true;
            } catch (InvalidInputException | LoginFailedException | DAOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
