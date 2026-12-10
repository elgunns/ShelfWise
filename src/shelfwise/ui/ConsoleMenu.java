package shelfwise.ui;

import shelfwise.model.Book;
import shelfwise.service.DefaultCatalog;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private Scanner scanner = new Scanner(System.in);
    private List<Book> catalog = DefaultCatalog.createBooks();

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readNumber();

            switch (choice) {
                case 1 -> System.out.println("View Pending Requests - coming soon");
                case 2 -> System.out.println("Process Next Request - coming soon");
                case 3 -> printCatalog();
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

    // For now this shows only the catalog. Copies and budget will be added later.
    private void printCatalog() {
        System.out.println("--- Book Catalog ---");
        for (Book book : catalog) {
            System.out.printf("%-30s %-20s %-12s $%s%n",
                    book.title(), book.author(), book.genre(), book.price());
        }
    }

    // Reads one line and turns it into a number.
    // Returns -1 if the user typed something that is not a number.
    private int readNumber() {
        if (!scanner.hasNextLine()) {
            return 0; // input was closed, so we exit
        }
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
