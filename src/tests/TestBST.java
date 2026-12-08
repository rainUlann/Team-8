import java.util.ArrayList;

/** Tests for BinarySearchTree. */
public class TestBST extends TestHelper {

    private static Product p(int id) {
        return new Product(id, "Item " + id, "Test", 10.0, 5, 4.0);
    }

    public static void runAll() {
        section("BinarySearchTree");
        BinarySearchTree tree = new BinarySearchTree();

        // Empty tree
        check("new tree is empty", tree.isEmpty() && tree.size() == 0);
        check("search in empty tree returns null", tree.search(5) == null);
        check("delete from empty tree returns false", !tree.delete(5));
        checkEquals("height of empty tree", 0, tree.height());

        // Normal cases
        int[] ids = {50, 30, 70, 20, 40, 60, 80};
        for (int id : ids) {
            check("insert " + id, tree.insert(p(id)));
        }
        checkEquals("size after inserts", 7, tree.size());
        checkEquals("height of balanced 7-node tree", 3, tree.height());
        check("search finds an existing ID", tree.search(60) != null && tree.search(60).getId() == 60);
        check("search for missing ID returns null", tree.search(99) == null);

        // Duplicate key
        check("duplicate ID is rejected", !tree.insert(p(40)));
        checkEquals("size unchanged after duplicate", 7, tree.size());

        // In-order traversal must be sorted
        String order = "";
        for (Product product : tree.inOrder()) {
            order += product.getId() + " ";
        }
        checkEquals("inOrder is sorted", "20 30 40 50 60 70 80 ", order);

        // Delete: leaf, one child, two children, root
        check("delete a leaf (20)", tree.delete(20));
        check("deleted leaf is gone", tree.search(20) == null);
        check("delete node with one child (30)", tree.delete(30)); // 30 now has only the right child 40
        check("40 still found after deleting 30", tree.search(40) != null);
        check("delete node with two children (70)", tree.delete(70));
        check("60 and 80 still found after deleting 70", tree.search(60) != null && tree.search(80) != null);
        check("delete the root (50)", tree.delete(50));
        ArrayList<Product> rest = tree.inOrder();
        String left = "";
        for (Product product : rest) {
            left += product.getId() + " ";
        }
        checkEquals("tree is still sorted after deletes", "40 60 80 ", left);
        check("delete missing ID returns false", !tree.delete(12345));

        // Worst-case shape: sorted inserts make a line (height = n)
        BinarySearchTree line = new BinarySearchTree();
        for (int i = 1; i <= 5; i++) {
            line.insert(p(i));
        }
        checkEquals("sorted inserts give height 5 (worst case)", 5, line.height());

        expectException("insert null", IllegalArgumentException.class, () -> new BinarySearchTree().insert(null));
    }
}
