import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

/** Tests for all five sorting algorithms. */
public class TestSorting extends TestHelper {

    private static final Comparator<Integer> BY_VALUE = (a, b) -> Integer.compare(a, b);

    public static void runAll() {
        for (int choice = 1; choice <= 5; choice++) {
            testAlgorithm(choice);
        }

        section("Sorting - products and invalid input");
        Product[] products = {
            new Product(3, "Cherry", "A", 30, 1, 3.0),
            new Product(1, "banana", "A", 10, 1, 5.0),
            new Product(2, "Apple", "A", 20, 1, 4.0)
        };
        Sorting.mergeSort(products, Product.BY_NAME);
        checkEquals("Merge Sort products by name (ignore case)", "Apple", products[0].getName());
        Sorting.quickSort(products, Product.BY_PRICE);
        checkEquals("Quick Sort products by price", 10.0, products[0].getPrice());
        Sorting.insertionSort(products, Product.BY_RATING_HIGH_FIRST);
        checkEquals("Insertion Sort by rating, highest first", 5.0, products[0].getRating());

        // Stability: equal items keep their original order (Bubble, Insertion, Merge are stable)
        Product[] ties = {
            new Product(1, "First", "A", 10, 1, 1.0),
            new Product(2, "Second", "A", 10, 1, 1.0),
            new Product(3, "Third", "A", 10, 1, 1.0)
        };
        Sorting.mergeSort(ties, Product.BY_PRICE);
        checkEquals("Merge Sort is stable", 1, ties[0].getId());

        expectException("null array", IllegalArgumentException.class, () -> Sorting.bubbleSort(null, BY_VALUE));
        expectException("null comparator", IllegalArgumentException.class,
                () -> Sorting.quickSort(new Integer[]{2, 1}, null));
        expectException("invalid algorithm choice", IllegalArgumentException.class,
                () -> Sorting.sortByChoice(9, new Integer[]{1}, BY_VALUE));
    }

    private static void testAlgorithm(int choice) {
        String name = Sorting.NAMES[choice - 1];
        section(name);

        check("empty array", runs(choice, new Integer[]{}));
        check("one element", runs(choice, new Integer[]{5}));
        check("two elements out of order", runs(choice, new Integer[]{9, 1}));
        check("already sorted", runs(choice, new Integer[]{1, 2, 3, 4, 5}));
        check("reverse sorted", runs(choice, new Integer[]{5, 4, 3, 2, 1}));
        check("all equal", runs(choice, new Integer[]{7, 7, 7, 7}));
        check("duplicates mixed in", runs(choice, new Integer[]{4, 2, 4, 1, 2, 4}));
        check("negative numbers", runs(choice, new Integer[]{3, -1, -7, 0, 2}));

        Random random = new Random(1);
        Integer[] big = new Integer[500];
        for (int i = 0; i < big.length; i++) {
            big[i] = random.nextInt(1000);
        }
        check("500 random numbers", runs(choice, big));
    }

    // Sorts a copy with our algorithm and compares with Java's built-in sort
    private static boolean runs(int choice, Integer[] input) {
        Integer[] mine = input.clone();
        Integer[] expected = input.clone();
        Sorting.sortByChoice(choice, mine, BY_VALUE);
        Arrays.sort(expected);
        return Arrays.equals(mine, expected) && Sorting.isSorted(mine, BY_VALUE);
    }
}
