import java.util.LinkedList;
import java.util.List;

public class Inventory {

    private LinkedList<Book> books;

    public Inventory() {
        this.books = new LinkedList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void displayInventory() {
        if (books.isEmpty()) {
            System.out.println("The inventory is empty.");
            return;
        }
        System.out.println("\n--- Bookstore Inventory ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
        System.out.println("---------------------------\n");
    }

    public Book linearSearch(String title) {
        String searchTitle = title.toLowerCase();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(searchTitle)) {
                return book;
            }
        }
        return null;
    }

    public void sortBooksByTitle() {
        if (books.size() < 2) {
            System.out.println("Not enough books to sort.");
            return;
        }

        int n = books.size();
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (books.get(j).getTitle().compareTo(books.get(j + 1).getTitle()) > 0) {
                    Book temp = books.get(j);
                    books.set(j, books.get(j + 1));
                    books.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        System.out.println("Inventory successfully sorted by Title (A-Z).");
    }
}