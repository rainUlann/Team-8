import java.util.ArrayList;

/**
 * Our own Binary Search Tree (BST) that stores products by product ID.
 * Smaller IDs go to the left, bigger IDs go to the right.
 * Duplicate IDs are NOT allowed.
 *
 * Time:  insert / search / delete = O(log n) on average, O(n) worst case (tree shaped like a line)
 *        inOrder = O(n)
 * Space: O(n) to store the tree; recursion uses O(h) extra, where h = height of the tree
 */
public class BinarySearchTree {

    private static class Node {
        Product product;
        Node left;
        Node right;

        Node(Product product) {
            this.product = product;
        }
    }

    private Node root;
    private int size;

    /** Returns true if added, false if the ID already exists. */
    public boolean insert(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (search(product.getId()) != null) {
            return false; // duplicate key
        }
        root = insertRecursive(root, product);
        size++;
        return true;
    }

    private Node insertRecursive(Node node, Product product) {
        if (node == null) {
            return new Node(product);
        }
        if (product.getId() < node.product.getId()) {
            node.left = insertRecursive(node.left, product);
        } else {
            node.right = insertRecursive(node.right, product);
        }
        return node;
    }

    /** Returns the product, or null if the ID is not in the tree. */
    public Product search(int id) {
        Node current = root;
        while (current != null) {
            if (id == current.product.getId()) {
                return current.product;
            } else if (id < current.product.getId()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    /** Returns true if deleted, false if the ID was not found. */
    public boolean delete(int id) {
        if (search(id) == null) {
            return false;
        }
        root = deleteRecursive(root, id);
        size--;
        return true;
    }

    private Node deleteRecursive(Node node, int id) {
        if (node == null) {
            return null;
        }
        if (id < node.product.getId()) {
            node.left = deleteRecursive(node.left, id);
        } else if (id > node.product.getId()) {
            node.right = deleteRecursive(node.right, id);
        } else {
            // Found the node to delete
            if (node.left == null) {
                return node.right;       // 0 or 1 child
            }
            if (node.right == null) {
                return node.left;        // 1 child
            }
            // 2 children: replace with the smallest node of the right side
            Node smallest = node.right;
            while (smallest.left != null) {
                smallest = smallest.left;
            }
            node.product = smallest.product;
            node.right = deleteRecursive(node.right, smallest.product.getId());
        }
        return node;
    }

    /** All products in ascending ID order (left, node, right). */
    public ArrayList<Product> inOrder() {
        ArrayList<Product> result = new ArrayList<>();
        inOrderRecursive(root, result);
        return result;
    }

    private void inOrderRecursive(Node node, ArrayList<Product> result) {
        if (node == null) {
            return;
        }
        inOrderRecursive(node.left, result);
        result.add(node.product);
        inOrderRecursive(node.right, result);
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightRecursive(node.left), heightRecursive(node.right));
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
