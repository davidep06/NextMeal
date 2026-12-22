package nextmeal.view.cli;

import nextmeal.dao.PersistenceMode;

import java.util.Scanner;

public class PersistenceModeCLI {

    private final Scanner scanner;

    public PersistenceModeCLI(Scanner scanner) {
        this.scanner = scanner;
    }

    public PersistenceMode choose() {

        while(true) {
            System.out.println("Choose the persistence mode:");
            System.out.println("1. Demo (in memory)");
            System.out.println("2. File (JSON)");
            System.out.println("3. Database (DBMS)");
            System.out.println("0. Exit");
            String choice = scanner.nextLine().trim();
            switch(choice) {
                case "1" -> { return PersistenceMode.DEMO; }
                case "2" -> { return PersistenceMode.FILE; }
                case "3" -> { return PersistenceMode.DBMS; }
                case "0" -> { return null; }
                default -> System.out.println("Choose 1, 2, 3 or 0");
            }
        }

    }

}
