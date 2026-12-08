/** Tests for Product and ProductCatalog. */
public class TestCatalog extends TestHelper {

    public static void runAll() {
        section("Product validation");
        expectException("ID 0", IllegalArgumentException.class, () -> new Product(0, "A", "C", 1, 1, 1));
        expectException("empty name", IllegalArgumentException.class, () -> new Product(1, "  ", "C", 1, 1, 1));
        expectException("negative price", IllegalArgumentException.class, () -> new Product(1, "A", "C", -1, 1, 1));
        expectException("negative stock", IllegalArgumentException.class, () -> new Product(1, "A", "C", 1, -1, 1));
        expectException("rating above 5", IllegalArgumentException.class, () -> new Product(1, "A", "C", 1, 1, 5.1));
        Product pen = new Product(1, "Pen", "Stationery", 10, 3, 4.5);
        pen.reduceStock(2);
        checkEquals("reduceStock lowers stock", 1, pen.getStock());
        expectException("reduceStock too much", IllegalArgumentException.class, () -> pen.reduceStock(5));
        expectException("reduceStock zero", IllegalArgumentException.class, () -> pen.reduceStock(0));

        section("ProductCatalog");
        ProductCatalog catalog = new ProductCatalog();
        check("new catalog is empty", catalog.isEmpty());
        catalog.addProduct(new Product(30, "Lamp", "Home", 500, 5, 4.0));
        catalog.addProduct(new Product(10, "Mouse", "Electronics", 300, 5, 4.5));
        catalog.addProduct(new Product(20, "Desk Lamp", "Home", 700, 5, 4.2));
        checkEquals("size after adds", 3, catalog.size());
        checkEquals("getAll keeps the added order", 30, catalog.getAll().get(0).getId());
        checkEquals("getSortedById sorts the copy", 10, catalog.getSortedById().get(0).getId());
        checkEquals("original order not changed by getSortedById", 30, catalog.getAll().get(0).getId());
        check("findById finds a product", catalog.findById(20) != null);
        check("findById returns null for missing", catalog.findById(99) == null);
        checkEquals("searchByName finds 2 lamps (case-insensitive)", 2, catalog.searchByName("LAMP").size());
        checkEquals("searchByName with no match", 0, catalog.searchByName("zzz").size());

        expectException("duplicate product ID", IllegalArgumentException.class,
                () -> catalog.addProduct(new Product(10, "Other", "X", 1, 1, 1)));
        expectException("add null product", IllegalArgumentException.class, () -> catalog.addProduct(null));
        expectException("empty search keyword", IllegalArgumentException.class, () -> catalog.searchByName(" "));

        catalog.removeProduct(20);
        checkEquals("size after remove", 2, catalog.size());
        check("removed product not found in BST", catalog.findById(20) == null);
        expectException("remove missing product", IllegalArgumentException.class, () -> catalog.removeProduct(20));
    }
}
