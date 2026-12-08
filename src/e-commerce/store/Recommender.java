import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 * Recommends products.
 * Idea: suggest the best-rated in-stock products from the same categories as the items in the cart.
 * If the cart is empty (or nothing is left in those categories) we suggest the best-rated products overall.
 *
 * Uses Java's built-in PriorityQueue with a Comparator (highest rating first, cheaper first if tied).
 * Time: O(n log n) to add n candidates and poll the top few. Space: O(n).
 */
public class Recommender {

    public static ArrayList<Product> recommend(ProductCatalog catalog, Cart cart, int limit) {
        if (catalog == null || cart == null) {
            throw new IllegalArgumentException("Catalog and cart cannot be null");
        }
        if (limit <= 0) {
            throw new IllegalArgumentException("Limit must be at least 1");
        }

        // Which categories are in the cart?
        ArrayList<String> categories = new ArrayList<>();
        for (CartItem item : cart.getItems()) {
            String category = item.getProduct().getCategory();
            if (!categories.contains(category)) {
                categories.add(category);
            }
        }

        PriorityQueue<Product> queue = new PriorityQueue<>((a, b) -> {
            int byRating = Double.compare(b.getRating(), a.getRating()); // higher rating first
            if (byRating != 0) {
                return byRating;
            }
            return Double.compare(a.getPrice(), b.getPrice());           // then cheaper first
        });

        addCandidates(queue, catalog, cart, categories);
        if (queue.isEmpty() && !categories.isEmpty()) {
            addCandidates(queue, catalog, cart, new ArrayList<String>()); // fall back to all categories
        }

        ArrayList<Product> result = new ArrayList<>();
        while (!queue.isEmpty() && result.size() < limit) {
            result.add(queue.poll());
        }
        return result;
    }

    // An empty 'categories' list means "any category is fine"
    private static void addCandidates(PriorityQueue<Product> queue, ProductCatalog catalog,
                                      Cart cart, ArrayList<String> categories) {
        for (Product p : catalog.getAll()) {
            if (p.getStock() == 0 || cart.contains(p.getId())) {
                continue;
            }
            if (!categories.isEmpty() && !categories.contains(p.getCategory())) {
                continue;
            }
            queue.add(p);
        }
    }
}
