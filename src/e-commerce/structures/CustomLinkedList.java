import java.util.Iterator;

/**
 * Our own singly linked list (we do NOT use java.util.LinkedList).
 * Used for the shopping cart and the order history.
 *
 * Time:  addFirst/addLast/removeFirst = O(1), get/removeAt = O(n)
 * Space: O(1) extra for each operation
 */
public class CustomLinkedList<T> implements Iterable<T> {

    // One box in the chain: holds data and a pointer to the next box
    private static class Node<E> {
        E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> head; // first node
    private Node<T> tail; // last node
    private int size;

    public void addFirst(T item) {
        Node<T> node = new Node<>(item);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = node; // list was empty
        }
        size++;
    }

    public void addLast(T item) {
        Node<T> node = new Node<>(item);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public T removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }
        T data = head.data;
        head = head.next;
        if (head == null) {
            tail = null; // list became empty
        }
        size--;
        return data;
    }

    public T get(int index) {
        checkIndex(index);
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public T removeAt(int index) {
        checkIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        Node<T> previous = head;
        for (int i = 0; i < index - 1; i++) {
            previous = previous.next;
        }
        Node<T> target = previous.next;
        previous.next = target.next;
        if (target == tail) {
            tail = previous;
        }
        size--;
        return target.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index " + index + " (size is " + size + ")");
        }
    }

    // Lets us use: for (Item x : list) { ... }
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}
