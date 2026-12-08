/** Tests for CustomStack and CustomQueue. */
public class TestStackAndQueue extends TestHelper {

    public static void runAll() {
        section("CustomStack");
        CustomStack<Integer> stack = new CustomStack<>();
        check("new stack is empty", stack.isEmpty());
        stack.push(1);
        stack.push(2);
        stack.push(3);
        checkEquals("peek shows the top", 3, stack.peek());
        checkEquals("pop returns last pushed (LIFO)", 3, stack.pop());
        checkEquals("next pop", 2, stack.pop());
        checkEquals("size after pops", 1, stack.size());

        CustomStack<Integer> big = new CustomStack<>();
        for (int i = 0; i < 25; i++) { // more than the starting capacity (10)
            big.push(i);
        }
        checkEquals("stack grows past its starting size", 25, big.size());
        checkEquals("top after growing", 24, big.pop());

        expectException("pop on empty stack", IllegalStateException.class, () -> new CustomStack<Integer>().pop());
        expectException("peek on empty stack", IllegalStateException.class, () -> new CustomStack<Integer>().peek());

        section("CustomQueue");
        CustomQueue<String> queue = new CustomQueue<>();
        check("new queue is empty", queue.isEmpty());
        queue.enqueue("first");
        queue.enqueue("second");
        queue.enqueue("third");
        checkEquals("peek shows the front", "first", queue.peek());
        checkEquals("toArrayList keeps order", "[first, second, third]", queue.toArrayList().toString());
        checkEquals("dequeue returns first added (FIFO)", "first", queue.dequeue());
        checkEquals("dequeue again", "second", queue.dequeue());
        checkEquals("size after 2 dequeues", 1, queue.size());
        queue.dequeue();
        check("queue empty after removing everything", queue.isEmpty());
        queue.enqueue("again"); // rear pointer must be reset correctly
        checkEquals("enqueue works after the queue was emptied", "again", queue.peek());

        expectException("dequeue on empty queue", IllegalStateException.class, () -> new CustomQueue<String>().dequeue());
        expectException("peek on empty queue", IllegalStateException.class, () -> new CustomQueue<String>().peek());
    }
}
