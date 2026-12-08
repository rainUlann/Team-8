import java.util.List;

/**
 * Sequential Search and Binary Search (iterative + recursive) on a list of products by ID.
 * Each method returns the INDEX of the product in the list, or -1 if it is not found.
 *
 * Sequential search: O(n) time, O(1) space. Works on any list.
 * Binary search:     O(log n) time. Iterative = O(1) space, Recursive = O(log n) space (call stack).
 *                    ONLY works when the list is sorted by ID.
 *
 * Safety: the binary searches first check that the list really is sorted and throw an error if it is not.
 * That check costs O(n); we keep it so binary search can never silently give wrong answers.
 */
public class Searching {

    public static int sequentialSearch(List<Product> list, int id) {
        checkList(list);
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearchIterative(List<Product> sortedList, int id) {
        checkList(sortedList);
        requireSortedById(sortedList);
        int low = 0;
        int high = sortedList.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midId = sortedList.get(mid).getId();
            if (midId == id) {
                return mid;
            } else if (id < midId) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }

    public static int binarySearchRecursive(List<Product> sortedList, int id) {
        checkList(sortedList);
        requireSortedById(sortedList);
        return binaryHelper(sortedList, id, 0, sortedList.size() - 1);
    }

    private static int binaryHelper(List<Product> list, int id, int low, int high) {
        if (low > high) {
            return -1; // not found
        }
        int mid = low + (high - low) / 2;
        int midId = list.get(mid).getId();
        if (midId == id) {
            return mid;
        } else if (id < midId) {
            return binaryHelper(list, id, low, mid - 1);
        } else {
            return binaryHelper(list, id, mid + 1, high);
        }
    }

    public static boolean isSortedById(List<Product> list) {
        checkList(list);
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i).getId() > list.get(i + 1).getId()) {
                return false;
            }
        }
        return true;
    }

    private static void requireSortedById(List<Product> list) {
        if (!isSortedById(list)) {
            throw new IllegalArgumentException("Binary search needs a list sorted by ID. Sort it first.");
        }
    }

    private static void checkList(List<Product> list) {
        if (list == null) {
            throw new IllegalArgumentException("List cannot be null");
        }
    }
}
