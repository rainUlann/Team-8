import java.util.Comparator;

/** A customer order. urgency 1-3 is only used for express orders (1 = most urgent). */
public class Order {

    /**
     * Rule for the express priority queue:
     * 1) lower urgency number first, 2) if tied, the older order (smaller ID) first.
     */
    public static final Comparator<Order> EXPRESS_PRIORITY = (a, b) -> {
        int byUrgency = Integer.compare(a.urgency, b.urgency);
        if (byUrgency != 0) {
            return byUrgency;
        }
        return Integer.compare(a.id, b.id);
    };

    private final int id;
    private final String customerName;
    private final String location;
    private final CustomLinkedList<CartItem> items;
    private final boolean express;
    private final int urgency;
    private final double total;
    private String status = "PENDING";

    public Order(int id, String customerName, String location,
                 CustomLinkedList<CartItem> items, boolean express, int urgency) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Delivery location cannot be empty");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("An order needs at least one item");
        }
        if (express && (urgency < 1 || urgency > 3)) {
            throw new IllegalArgumentException("Express urgency must be 1, 2 or 3");
        }
        this.id = id;
        this.customerName = customerName.trim();
        this.location = location.trim();
        this.items = items;
        this.express = express;
        this.urgency = express ? urgency : 0;

        double sum = 0;
        for (CartItem item : items) {
            sum += item.getSubtotal();
        }
        this.total = sum;
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getLocation() { return location; }
    public CustomLinkedList<CartItem> getItems() { return items; }
    public boolean isExpress() { return express; }
    public int getUrgency() { return urgency; }
    public double getTotal() { return total; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        String type = express ? "EXPRESS(urgency " + urgency + ")" : "STANDARD";
        return String.format("#%d | %-10s | %-14s | %-16s | %d item(s) | total %.2f | %s",
                id, customerName, location, type, items.size(), total, status);
    }
}
