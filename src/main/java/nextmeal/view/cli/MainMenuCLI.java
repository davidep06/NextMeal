package nextmeal.view.cli;

import java.util.Scanner;

public class MainMenuCLI {

    private final Scanner scanner;
    private final SearchRecipeCLI searchRecipeCLI;

    public MainMenuCLI(Scanner scanner, SearchRecipeCLI searchRecipeCLI) {
        this.scanner = scanner;
        this.searchRecipeCLI = searchRecipeCLI;
    }

    public void run() {

        boolean exit = false;
        while(!exit) {
            System.out.println("1. Search recipes");
            System.out.println("0. Exit");
            String choice = scanner.nextLine().trim();
            switch(choice) {
                case "1" -> searchRecipeCLI.run();
                case "0" -> exit = true;
                default -> System.out.println("Choose 1 or 0");
            }
        }

    }

}
