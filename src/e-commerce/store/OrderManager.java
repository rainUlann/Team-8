import java.util.ArrayList;
import java.util.Arrays;

/**
 * Handles placing and processing orders.
 *  - Standard orders wait in a CustomQueue (first come, first served).
 *  - Express orders wait in a MinHeap priority queue (most urgent first).
 *  - Processed orders are saved in the order history (CustomLinkedList).
 *
 * Rule: express orders are ALWAYS processed before standard orders.
 *
 * Time: place standard order O(1) + O(n) for checking items, place express O(log n),
 *       process next O(1) for standard, O(log n) for express
 */
public class OrderManager {

    private final CustomQueue<Order> standardQueue = new CustomQueue<>();
    private final MinHeap<Order> expressQueue = new MinHeap<>(Order.EXPRESS_PRIORITY);
    private final CustomLinkedList<Order> history = new CustomLinkedList<>();
    private int nextOrderId = 1001;

    /** Turns the cart into an order, reduces stock, and empties the cart. */
    public Order placeOrder(String customerName, String location, Cart cart, boolean express, int urgency) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Delivery location cannot be empty");
        }
        if (cart == null || cart.isEmpty()) {
            throw new IllegalStateException("Cart is empty. Add items before checking out.");
        }
        if (express && (urgency < 1 || urgency > 3)) {
            throw new IllegalArgumentException("Express urgency must be 1, 2 or 3");
        }
        // Check stock again (it may have changed since the item was added)
        for (CartItem item : cart.getItems()) {
            if (item.getQuantity() > item.getProduct().getStock()) {
                throw new IllegalStateException("Not enough stock for " + item.getProduct().getName());
            }
        }
        CustomLinkedList<CartItem> orderItems = new CustomLinkedList<>();
        for (CartItem item : cart.getItems()) {
            item.getProduct().reduceStock(item.getQuantity());
            orderItems.addLast(item);
        }
        Order order = new Order(nextOrderId, customerName, location, orderItems, express, urgency);
        nextOrderId++;

        if (express) {
            expressQueue.insert(order);
        } else {
            standardQueue.enqueue(order);
        }
        cart.clear();
        return order;
    }

    /** Processes the next order. Returns null if there are no pending orders. */
    public Order processNextOrder() {
        Order order;
        if (!expressQueue.isEmpty()) {
            order = expressQueue.extractMin();
        } else if (!standardQueue.isEmpty()) {
            order = standardQueue.dequeue();
        } else {
            return null;
        }
        order.setStatus("PROCESSED");
        history.addLast(order);
        return order;
    }

    /** Pending express orders, most urgent first (we sort a copy with our own Insertion Sort). */
    public ArrayList<Order> getPendingExpress() {
        Order[] array = expressQueue.toArrayList().toArray(new Order[0]);
        Sorting.insertionSort(array, Order.EXPRESS_PRIORITY);
        return new ArrayList<>(Arrays.asList(array));
    }

    /** Pending standard orders in the order they will be processed. */
    public ArrayList<Order> getPendingStandard() {
        return standardQueue.toArrayList();
    }

    public ArrayList<Order> getAllPending() {
        ArrayList<Order> all = getPendingExpress();
        all.addAll(getPendingStandard());
        return all;
    }

    public int pendingCount() {
        return expressQueue.size() + standardQueue.size();
    }

    public CustomLinkedList<Order> getHistory() {
        return history;
    }
}
