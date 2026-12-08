import java.util.Arrays;

/**
 * Our own stack (Last In, First Out) built on an array that grows when full.
 * Used by Depth-First Search (DFS) in the delivery graph.
 *
 * Time:  push (amortized), pop, peek = O(1)
 * Space: O(n) to store n items
 */
public class CustomStack<T> {

    private Object[] data = new Object[10];
    private int size = 0;

    public void push(T item) {
        if (size == data.length) {
            data = Arrays.copyOf(data, size * 2); // double the array when full
        }
        data[size] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }
        size--;
        T item = (T) data[size];
        data[size] = null;
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }
        return (T) data[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
