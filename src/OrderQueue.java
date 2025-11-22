import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {

    private Queue<String> customerOrders;

    public OrderQueue() {
        this.customerOrders = new LinkedList<>();
    }

    public void addOrder(String bookTitle) {
        customerOrders.add(bookTitle);
        System.out.println("Order added to queue: " + bookTitle);
    }

    public void processOrder() {
        if (customerOrders.isEmpty()) {
            System.out.println("The order queue is currently empty.");
            return;
        }
        String processedOrder = customerOrders.remove();
        System.out.println("Order processed: " + processedOrder);
    }

    public void displayOrders() {
        if (customerOrders.isEmpty()) {
            System.out.println("No pending orders in the queue.");
            return;
        }
        System.out.println("\n--- Pending Customer Orders (FIFO) ---");
        int i = 1;
        for (String order : customerOrders) {
            System.out.println((i++) + ". " + order);
        }
        System.out.println("--------------------------------------\n");
    }
}