import java.util.Comparator;

/** Tests for MinHeap (our priority queue). */
public class TestMinHeap extends TestHelper {

    public static void runAll() {
        section("MinHeap");
        Comparator<Integer> byValue = (a, b) -> Integer.compare(a, b);

        MinHeap<Integer> heap = new MinHeap<>(byValue);
        check("new heap is empty", heap.isEmpty());

        int[] values = {50, 20, 40, 10, 30, 20, 5};
        for (int v : values) {
            heap.insert(v);
        }
        checkEquals("size after inserts", 7, heap.size());
        checkEquals("peek is the smallest", 5, heap.peek());

        String order = "";
        while (!heap.isEmpty()) {
            order += heap.extractMin() + " ";
        }
        checkEquals("extractMin gives sorted order (with duplicate)", "5 10 20 20 30 40 50 ", order);

        // A max-heap just by reversing the comparator
        MinHeap<Integer> maxFirst = new MinHeap<>((a, b) -> Integer.compare(b, a));
        maxFirst.insert(1);
        maxFirst.insert(9);
        maxFirst.insert(4);
        checkEquals("reversed comparator gives biggest first", 9, maxFirst.extractMin());

        MinHeap<Integer> single = new MinHeap<>(byValue);
        single.insert(42);
        checkEquals("extract from one-item heap", 42, single.extractMin());
        check("heap empty again", single.isEmpty());

        expectException("extractMin on empty heap", IllegalStateException.class,
                () -> new MinHeap<Integer>(byValue).extractMin());
        expectException("peek on empty heap", IllegalStateException.class,
                () -> new MinHeap<Integer>(byValue).peek());
        expectException("insert null", IllegalArgumentException.class,
                () -> new MinHeap<Integer>(byValue).insert(null));
        expectException("null comparator", IllegalArgumentException.class, () -> new MinHeap<Integer>(null));
    }
}
