/** Tests for CustomLinkedList. (Extends TestHelper so we can call check(...) directly.) */
public class TestLinkedList extends TestHelper {

    public static void runAll() {
        section("CustomLinkedList");

        // Normal cases
        CustomLinkedList<String> list = new CustomLinkedList<>();
        check("new list is empty", list.isEmpty() && list.size() == 0);

        list.addLast("B");
        list.addLast("C");
        list.addFirst("A");
        checkEquals("size after 3 adds", 3, list.size());
        checkEquals("get(0) after addFirst", "A", list.get(0));
        checkEquals("get(2) is the last item", "C", list.get(2));

        checkEquals("removeFirst returns first item", "A", list.removeFirst());
        checkEquals("size after removeFirst", 2, list.size());

        list.addLast("D");
        checkEquals("removeAt(1) removes the middle item", "C", list.removeAt(1));
        checkEquals("removeAt(last) removes the last item", "D", list.removeAt(1));
        list.addLast("E"); // tail must still work after removing the last item
        checkEquals("addLast works after removing the tail", "E", list.get(list.size() - 1));

        String joined = "";
        for (String s : list) {
            joined += s;
        }
        checkEquals("for-each visits items in order", "BE", joined);

        list.clear();
        check("clear empties the list", list.isEmpty());

        // Boundary cases
        CustomLinkedList<Integer> one = new CustomLinkedList<>();
        one.addLast(7);
        checkEquals("removeAt(0) on a one-item list", 7, one.removeAt(0));
        check("list is empty again", one.isEmpty());
        one.addFirst(8);
        checkEquals("addFirst works after list became empty", 8, one.get(0));

        // Invalid operations
        expectException("removeFirst on empty list", IllegalStateException.class,
                () -> new CustomLinkedList<String>().removeFirst());
        expectException("get(-1)", IndexOutOfBoundsException.class, () -> one.get(-1));
        expectException("get(size)", IndexOutOfBoundsException.class, () -> one.get(1));
        expectException("removeAt on empty list", IndexOutOfBoundsException.class,
                () -> new CustomLinkedList<String>().removeAt(0));
        expectException("removeAt(5) too big", IndexOutOfBoundsException.class, () -> one.removeAt(5));
    }
}
