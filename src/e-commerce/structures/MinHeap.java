import java.util.ArrayList;
import java.util.Comparator;

/**
 * Our own binary min-heap. We use it as the PRIORITY QUEUE for express orders:
 * the "smallest" item according to the Comparator comes out first.
 *
 * The heap is stored in an ArrayList. For the item at index i:
 *   parent = (i - 1) / 2,  left child = 2i + 1,  right child = 2i + 2
 *
 * Time:  insert = O(log n), extractMin = O(log n), peek = O(1)
 * Space: O(n) to store n items (O(1) extra per operation)
 */
public class MinHeap<T> {

    private final ArrayList<T> data = new ArrayList<>();
    private final Comparator<T> comparator;

    public MinHeap(Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
        this.comparator = comparator;
    }

    public void insert(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot insert null into the heap");
        }
        data.add(item);
        moveUp(data.size() - 1);
    }

    public T extractMin() {
        if (data.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        T min = data.get(0);
        T last = data.remove(data.size() - 1);
        if (!data.isEmpty()) {
            data.set(0, last);
            moveDown(0);
        }
        return min;
    }

    public T peek() {
        if (data.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return data.get(0);
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }

    public int size() {
        return data.size();
    }

    /** Copy of the items in heap (not sorted) order. Does not change the heap. */
    public ArrayList<T> toArrayList() {
        return new ArrayList<>(data);
    }

    // Swap an item with its parent while it is smaller than the parent
    private void moveUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (comparator.compare(data.get(i), data.get(parent)) < 0) {
                swap(i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }

    // Swap an item with its smallest child while a child is smaller
    private void moveDown(int i) {
        int n = data.size();
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;
            if (left < n && comparator.compare(data.get(left), data.get(smallest)) < 0) {
                smallest = left;
            }
            if (right < n && comparator.compare(data.get(right), data.get(smallest)) < 0) {
                smallest = right;
            }
            if (smallest == i) {
                break;
            }
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int a, int b) {
        T temp = data.get(a);
        data.set(a, data.get(b));
        data.set(b, temp);
    }
}
