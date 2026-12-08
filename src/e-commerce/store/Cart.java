/**
 * The shopping cart. Items are stored in our own CustomLinkedList.
 * Time: addItem / findItem = O(n) (we look through the list), removeItem = O(n), total = O(n)
 */
public class Cart {

    private final CustomLinkedList<CartItem> items = new CustomLinkedList<>();

    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product not found");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        CartItem existing = findItem(product.getId());
        int alreadyInCart = (existing == null) ? 0 : existing.getQuantity();
        if (alreadyInCart + quantity > product.getStock()) {
            throw new IllegalArgumentException("Not enough stock. Available: " + product.getStock()
                    + ", already in cart: " + alreadyInCart);
        }
        if (existing != null) {
            existing.setQuantity(alreadyInCart + quantity); // same product: just add to the quantity
        } else {
            items.addLast(new CartItem(product, quantity));
        }
    }

    /** index starts at 0. Throws IndexOutOfBoundsException if the index is invalid. */
    public CartItem removeItem(int index) {
        return items.removeAt(index);
    }

    public CartItem findItem(int productId) {
        for (CartItem item : items) {
            if (item.getProduct().getId() == productId) {
                return item;
            }
        }
        return null;
    }

    public boolean contains(int productId) {
        return findItem(productId) != null;
    }

    public double getTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public CustomLinkedList<CartItem> getItems() {
        return items;
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}
