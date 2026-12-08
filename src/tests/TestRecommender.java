import java.util.ArrayList;

/** Tests for Recommender (uses Java's PriorityQueue with a Comparator). */
public class TestRecommender extends TestHelper {

    public static void runAll() {
        section("Recommender");
        ProductCatalog catalog = new ProductCatalog();
        catalog.addProduct(new Product(1, "Mouse", "Electronics", 300, 5, 4.0));
        catalog.addProduct(new Product(2, "Keyboard", "Electronics", 800, 5, 4.8));
        catalog.addProduct(new Product(3, "Charger", "Electronics", 200, 5, 4.8)); // same rating, cheaper
        catalog.addProduct(new Product(4, "Case", "Electronics", 100, 0, 5.0));    // out of stock
        catalog.addProduct(new Product(5, "Pen", "Stationery", 20, 5, 4.9));

        Cart cart = new Cart();
        ArrayList<Product> top = Recommender.recommend(catalog, cart, 2);
        checkEquals("empty cart: best rated overall first", 5, top.get(0).getId());
        checkEquals("empty cart: limit is respected", 2, top.size());

        cart.addItem(catalog.findById(1), 1); // Electronics in the cart
        ArrayList<Product> picks = Recommender.recommend(catalog, cart, 5);
        checkEquals("same category only, no stationery", 2, picks.size());
        checkEquals("highest rating first; tie goes to the cheaper one", 3, picks.get(0).getId());
        checkEquals("second pick", 2, picks.get(1).getId());
        boolean hasMouse = false;
        boolean hasOutOfStock = false;
        for (Product p : picks) {
            if (p.getId() == 1) hasMouse = true;
            if (p.getId() == 4) hasOutOfStock = true;
        }
        check("items already in the cart are not recommended", !hasMouse);
        check("out-of-stock items are not recommended", !hasOutOfStock);

        // Nothing left in that category -> fall back to everything else
        ProductCatalog small = new ProductCatalog();
        small.addProduct(new Product(1, "Mouse", "Electronics", 300, 5, 4.0));
        small.addProduct(new Product(2, "Pen", "Stationery", 20, 5, 4.9));
        Cart c2 = new Cart();
        c2.addItem(small.findById(1), 1);
        checkEquals("falls back to other categories", 2, Recommender.recommend(small, c2, 3).get(0).getId());

        check("empty catalog gives empty list", Recommender.recommend(new ProductCatalog(), cart, 3).isEmpty());
        expectException("limit 0", IllegalArgumentException.class, () -> Recommender.recommend(catalog, cart, 0));
        expectException("null catalog", IllegalArgumentException.class, () -> Recommender.recommend(null, cart, 3));
    }
}
