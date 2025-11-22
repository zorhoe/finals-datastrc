import java.util.Scanner;

public class Main {

    private Inventory inventory;
    private OrderQueue orderQueue;
    private Scanner scanner;

    public Main() {
        this.inventory = new Inventory();
        this.orderQueue = new OrderQueue();
        this.scanner = new Scanner(System.in);
        initializeInventory();
    }

    private void initializeInventory() {
        inventory.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", 10.99));
        inventory.addBook(new Book("To Kill a Mockingbird", "Harper Lee", "9780061120084", 12.50));
        inventory.addBook(new Book("1984", "George Orwell", "9780451524935", 9.75));
        inventory.addBook(new Book("Moby Dick", "Herman Melville", "9780142437247", 14.99));
        System.out.println("\nInitial inventory loaded.\n");
    }

    public void run() {
        int choice = -1;
        while (choice != 0) {
            displayMenu();
            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        inventory.displayInventory();
                        break;
                    case 3:
                        searchBook();
                        break;
                    case 4:
                        inventory.sortBooksByTitle();
                        break;
                    case 5:
                        addOrder();
                        break;
                    case 6:
                        orderQueue.processOrder();
                        break;
                    case 7:
                        orderQueue.displayOrders();
                        break;
                    case 0:
                        System.out.println("Exiting Bookstore Management System. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                choice = -1;
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n=============================================");
        System.out.println("  Bookstore Inventory Management System Menu");
        System.out.println("=============================================");
        System.out.println("1. Add New Book to Inventory (Inventory)");
        System.out.println("2. Display All Books (Inventory)");
        System.out.println("3. Search for a Book by Title (Linear Search)");
        System.out.println("4. Sort Books by Title (Bubble Sort)");
        System.out.println("---------------------------------------------");
        System.out.println("5. Add Customer Order (Queue)");
        System.out.println("6. Process Next Order (Queue)");
        System.out.println("7. Display Pending Orders (Queue)");
        System.out.println("0. Exit");
        System.out.println("---------------------------------------------");
    }

    private void addBook() {
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        double price = 0.0;
        try {
            System.out.print("Enter Price: ");
            price = Double.parseDouble(scanner.nextLine());
            inventory.addBook(new Book(title, author, isbn, price));
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format. Book not added.");
        }
    }

    private void searchBook() {
        System.out.print("Enter the title (or partial title) to search: ");
        String title = scanner.nextLine();
        Book foundBook = inventory.linearSearch(title);

        if (foundBook != null) {
            System.out.println("\nBook Found:");
            System.out.println(foundBook);
        } else {
            System.out.println("\nBook with title '" + title + "' not found in inventory.");
        }
    }

    private void addOrder() {
        System.out.print("Enter the title of the book to order: ");
        String title = scanner.nextLine();
        orderQueue.addOrder(title);
    }

    public static void main(String[] args) {
        Main manager = new Main();
        manager.run();
    }
}