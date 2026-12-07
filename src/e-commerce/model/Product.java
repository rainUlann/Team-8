import java.util.Comparator;

/** One item sold in the store. */
public class Product {

    // Ready-made ways to compare products (used by the sorting algorithms)
    public static final Comparator<Product> BY_ID = (a, b) -> Integer.compare(a.id, b.id);
    public static final Comparator<Product> BY_PRICE = (a, b) -> Double.compare(a.price, b.price);
    public static final Comparator<Product> BY_NAME = (a, b) -> a.name.compareToIgnoreCase(b.name);
    public static final Comparator<Product> BY_RATING_HIGH_FIRST = (a, b) -> Double.compare(b.rating, a.rating);

    private final int id;
    private final String name;
    private final String category;
    private final double price;
    private int stock;
    private final double rating;

    public Product(int id, String name, String category, double price, int stock, double rating) {
        if (id <= 0) {
            throw new IllegalArgumentException("Product ID must be greater than 0");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        if (rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5");
        }
        this.id = id;
        this.name = name.trim();
        this.category = category.trim();
        this.price = price;
        this.stock = stock;
        this.rating = rating;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public double getRating() { return rating; }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (quantity > stock) {
            throw new IllegalArgumentException("Not enough stock for " + name);
        }
        stock -= quantity;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-24s %-12s %10.2f %6d %6.1f", id, name, category, price, stock, rating);
    }

    public static String tableHeader() {
        return String.format("%-5s %-24s %-12s %10s %6s %6s", "ID", "Name", "Category", "Price", "Stock", "Rating");
    }
}
