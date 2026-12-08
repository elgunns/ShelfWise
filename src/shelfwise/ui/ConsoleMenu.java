package shelfwise.ui;

import java.util.Scanner;

public class ConsoleMenu {

    private Scanner scanner = new Scanner(System.in);

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readNumber();

            switch (choice) {
                case 1 -> System.out.println("View Pending Requests - coming soon");
                case 2 -> System.out.println("Process Next Request - coming soon");
                case 3 -> System.out.println("View Inventory & Budget - coming soon");
                case 4 -> System.out.println("Order New Copies - coming soon");
                case 5 -> System.out.println("View Activity Log - coming soon");
                case 6 -> System.out.println("Library Statistics - coming soon");
                case 7 -> System.out.println("Save State - coming soon");
                case 8 -> System.out.println("Load State - coming soon");
                case 0 -> running = false;
                default -> System.out.println("Please enter a number from the menu.");
            }
        }

        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("======================================================");
        System.out.println(" SHELFWISE CITY LIBRARY");
        System.out.println("======================================================");
        System.out.println(" 1. View Pending Requests");
        System.out.println(" 2. Process Next Request");
        System.out.println(" 3. View Inventory & Budget");
        System.out.println(" 4. Order New Copies");
        System.out.println(" 5. View Activity Log");
        System.out.println(" 6. Library Statistics");
        System.out.println(" 7. Save State");
        System.out.println(" 8. Load State");
        System.out.println(" 0. Exit");
        System.out.print("Choose an option: ");
    }


    private int readNumber() {
        if (!scanner.hasNextLine()) {
            return 0;
        }
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
