/** Tests for Cart, Order and OrderManager (standard queue + express priority queue). */
public class TestCartAndOrders extends TestHelper {

    private static Product product(int id, double price, int stock) {
        return new Product(id, "Item " + id, "Test", price, stock, 4.0);
    }

    // Makes a cart holding one item, ready for checkout
    private static Cart cartWith(Product p) {
        Cart cart = new Cart();
        cart.addItem(p, 1);
        return cart;
    }

    public static void runAll() {
        testCart();
        testOrderManager();
    }

    private static void testCart() {
        section("Cart (linked list)");
        Product a = product(1, 100, 5);
        Product b = product(2, 50, 2);
        Cart cart = new Cart();

        check("new cart is empty", cart.isEmpty());
        checkEquals("empty cart total", 0.0, cart.getTotal());

        cart.addItem(a, 2);
        cart.addItem(b, 1);
        checkEquals("cart has 2 lines", 2, cart.size());
        checkEquals("cart total", 250.0, cart.getTotal());

        cart.addItem(a, 1); // same product: quantity grows, no new line
        checkEquals("adding the same product merges lines", 2, cart.size());
        checkEquals("merged quantity", 3, cart.findItem(1).getQuantity());

        expectException("quantity above stock", IllegalArgumentException.class, () -> cart.addItem(b, 2)); // 1 + 2 > 2
        expectException("quantity 0", IllegalArgumentException.class, () -> cart.addItem(a, 0));
        expectException("negative quantity", IllegalArgumentException.class, () -> cart.addItem(a, -3));
        expectException("null product", IllegalArgumentException.class, () -> cart.addItem(null, 1));
        expectException("remove with invalid index", IndexOutOfBoundsException.class, () -> cart.removeItem(5));
        expectException("remove with negative index", IndexOutOfBoundsException.class, () -> cart.removeItem(-1));

        CartItem removed = cart.removeItem(0);
        checkEquals("removeItem returns the removed line", 1, removed.getProduct().getId());
        check("removed product no longer in cart", !cart.contains(1));
        cart.clear();
        check("clear empties the cart", cart.isEmpty());
        expectException("remove from empty cart", IndexOutOfBoundsException.class, () -> cart.removeItem(0));
    }

    private static void testOrderManager() {
        section("OrderManager (queue + priority queue)");
        OrderManager manager = new OrderManager();

        // Empty structures
        check("process with no orders returns null", manager.processNextOrder() == null);
        checkEquals("no pending orders at start", 0, manager.pendingCount());
        check("history starts empty", manager.getHistory().isEmpty());

        // Place orders
        Product p = product(1, 100, 50);
        Order s1 = manager.placeOrder("Ana", "Mall", cartWith(p), false, 0);
        Order s2 = manager.placeOrder("Ben", "Park", cartWith(p), false, 0);
        Order e3 = manager.placeOrder("Cy", "Harbor", cartWith(p), true, 3);   // least urgent express
        Order e1 = manager.placeOrder("Di", "Airport", cartWith(p), true, 1);  // most urgent express
        Order e1b = manager.placeOrder("Ed", "Market", cartWith(p), true, 1); // same urgency, placed later

        checkEquals("order IDs increase", s1.getId() + 1, s2.getId());
        checkEquals("5 pending orders", 5, manager.pendingCount());
        checkEquals("stock was reduced by checkout", 45, p.getStock());
        checkEquals("2 standard pending", 2, manager.getPendingStandard().size());
        checkEquals("3 express pending", 3, manager.getPendingExpress().size());
        checkEquals("pending express list is sorted by priority", e1.getId(), manager.getPendingExpress().get(0).getId());

        // Processing order: express by urgency (ties by older ID), then standard FIFO
        checkEquals("1st processed: most urgent express", e1.getId(), manager.processNextOrder().getId());
        checkEquals("2nd processed: same urgency, placed later", e1b.getId(), manager.processNextOrder().getId());
        checkEquals("3rd processed: less urgent express", e3.getId(), manager.processNextOrder().getId());
        checkEquals("4th processed: first standard (FIFO)", s1.getId(), manager.processNextOrder().getId());
        checkEquals("5th processed: second standard", s2.getId(), manager.processNextOrder().getId());
        check("queue is empty after 5 orders", manager.processNextOrder() == null);
        checkEquals("history holds 5 orders", 5, manager.getHistory().size());
        checkEquals("history status is PROCESSED", "PROCESSED", manager.getHistory().get(0).getStatus());

        // Express order jumps ahead of an older standard order
        OrderManager m2 = new OrderManager();
        Order standard = m2.placeOrder("Old", "Mall", cartWith(p), false, 0);
        Order express = m2.placeOrder("New", "Mall", cartWith(p), true, 3);
        checkEquals("express beats an older standard order", express.getId(), m2.processNextOrder().getId());
        checkEquals("standard comes after", standard.getId(), m2.processNextOrder().getId());

        // Cart is emptied after checkout
        Cart cart = cartWith(p);
        manager.placeOrder("Fay", "Mall", cart, false, 0);
        check("cart is empty after checkout", cart.isEmpty());

        // Invalid operations
        expectException("checkout with empty cart", IllegalStateException.class,
                () -> manager.placeOrder("Ana", "Mall", new Cart(), false, 0));
        expectException("empty customer name", IllegalArgumentException.class,
                () -> manager.placeOrder(" ", "Mall", cartWith(p), false, 0));
        expectException("empty location", IllegalArgumentException.class,
                () -> manager.placeOrder("Ana", "", cartWith(p), false, 0));
        expectException("express urgency 0", IllegalArgumentException.class,
                () -> manager.placeOrder("Ana", "Mall", cartWith(p), true, 0));
        expectException("express urgency 4", IllegalArgumentException.class,
                () -> manager.placeOrder("Ana", "Mall", cartWith(p), true, 4));
        expectException("null cart", IllegalStateException.class,
                () -> manager.placeOrder("Ana", "Mall", null, false, 0));

        // Stock sold out between "add to cart" and checkout
        Product rare = product(9, 10, 1);
        Cart cartA = cartWith(rare);
        Cart cartB = cartWith(rare);
        manager.placeOrder("First", "Mall", cartA, false, 0);
        expectException("stock gone before checkout", IllegalStateException.class,
                () -> manager.placeOrder("Second", "Mall", cartB, false, 0));
    }
}
