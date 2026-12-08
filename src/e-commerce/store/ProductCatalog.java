import java.util.ArrayList;
import java.util.Arrays;

/**
 * The store's product catalog.
 * - An ArrayList keeps the products in the order they were added.
 * - A BST (by product ID) gives fast lookups and detects duplicate IDs.
 */
public class ProductCatalog {

    private final ArrayList<Product> products = new ArrayList<>();
    private final BinarySearchTree tree = new BinarySearchTree();

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (!tree.insert(product)) {
            throw new IllegalArgumentException("Duplicate product ID: " + product.getId());
        }
        products.add(product);
    }

    public void removeProduct(int id) {
        Product product = tree.search(id);
        if (product == null) {
            throw new IllegalArgumentException("No product with ID " + id);
        }
        tree.delete(id);
        products.remove(product);
    }

    /** Fast lookup using the BST. Returns null if not found. */
    public Product findById(int id) {
        return tree.search(id);
    }

    /** Case-insensitive keyword search on the product name (sequential). */
    public ArrayList<Product> searchByName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("Search keyword cannot be empty");
        }
        String lower = keyword.trim().toLowerCase();
        ArrayList<Product> matches = new ArrayList<>();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(lower)) {
                matches.add(p);
            }
        }
        return matches;
    }

    /** A copy of the catalog in the original order. */
    public ArrayList<Product> getAll() {
        return new ArrayList<>(products);
    }

    /** A sorted copy (by ID, using Merge Sort). Safe to use with binary search. */
    public ArrayList<Product> getSortedById() {
        Product[] array = products.toArray(new Product[0]);
        Sorting.mergeSort(array, Product.BY_ID);
        return new ArrayList<>(Arrays.asList(array));
    }

    public int size() {
        return products.size();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }
}
