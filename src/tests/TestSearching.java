import java.util.ArrayList;

/** Tests for Sequential, Iterative Binary and Recursive Binary search. */
public class TestSearching extends TestHelper {

    private static Product p(int id) {
        return new Product(id, "Item " + id, "Test", 10.0, 5, 4.0);
    }

    private static ArrayList<Product> listOf(int... ids) {
        ArrayList<Product> list = new ArrayList<>();
        for (int id : ids) {
            list.add(p(id));
        }
        return list;
    }

    public static void runAll() {
        section("Searching");
        ArrayList<Product> sorted = listOf(10, 20, 30, 40, 50);

        // Normal cases: all three methods must agree
        checkEquals("sequential finds 30", 2, Searching.sequentialSearch(sorted, 30));
        checkEquals("iterative binary finds 30", 2, Searching.binarySearchIterative(sorted, 30));
        checkEquals("recursive binary finds 30", 2, Searching.binarySearchRecursive(sorted, 30));

        // Boundary cases: first, last, missing
        checkEquals("iterative finds first", 0, Searching.binarySearchIterative(sorted, 10));
        checkEquals("recursive finds first", 0, Searching.binarySearchRecursive(sorted, 10));
        checkEquals("iterative finds last", 4, Searching.binarySearchIterative(sorted, 50));
        checkEquals("recursive finds last", 4, Searching.binarySearchRecursive(sorted, 50));
        checkEquals("missing ID below range", -1, Searching.binarySearchIterative(sorted, 5));
        checkEquals("missing ID above range", -1, Searching.binarySearchRecursive(sorted, 99));
        checkEquals("missing ID between items", -1, Searching.binarySearchIterative(sorted, 25));
        checkEquals("sequential missing ID", -1, Searching.sequentialSearch(sorted, 25));

        // Empty and single-item lists
        ArrayList<Product> empty = new ArrayList<>();
        checkEquals("sequential on empty list", -1, Searching.sequentialSearch(empty, 1));
        checkEquals("iterative binary on empty list", -1, Searching.binarySearchIterative(empty, 1));
        checkEquals("recursive binary on empty list", -1, Searching.binarySearchRecursive(empty, 1));
        ArrayList<Product> single = listOf(7);
        checkEquals("iterative binary on one item", 0, Searching.binarySearchIterative(single, 7));
        checkEquals("recursive binary on one item", 0, Searching.binarySearchRecursive(single, 7));

        // Binary search must refuse unsorted data
        ArrayList<Product> unsorted = listOf(30, 10, 20);
        check("isSortedById is true for sorted list", Searching.isSortedById(sorted));
        check("isSortedById is false for unsorted list", !Searching.isSortedById(unsorted));
        expectException("iterative binary on unsorted data", IllegalArgumentException.class,
                () -> Searching.binarySearchIterative(unsorted, 10));
        expectException("recursive binary on unsorted data", IllegalArgumentException.class,
                () -> Searching.binarySearchRecursive(unsorted, 10));
        checkEquals("sequential search works on unsorted data", 1, Searching.sequentialSearch(unsorted, 10));

        // After sorting with our Merge Sort, binary search is allowed
        ProductCatalog catalog = new ProductCatalog();
        for (Product product : unsorted) {
            catalog.addProduct(product);
        }
        ArrayList<Product> fixed = catalog.getSortedById();
        checkEquals("binary search works after sorting", 0, Searching.binarySearchIterative(fixed, 10));

        expectException("null list (sequential)", IllegalArgumentException.class,
                () -> Searching.sequentialSearch(null, 1));
        expectException("null list (binary)", IllegalArgumentException.class,
                () -> Searching.binarySearchIterative(null, 1));
    }
}
