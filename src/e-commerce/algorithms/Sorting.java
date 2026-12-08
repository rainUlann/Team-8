import java.util.Comparator;

/**
 * The five sorting algorithms, written by hand.
 * Every method takes an array and a Comparator (a rule that says which item goes first).
 * The array is sorted IN PLACE, so give each algorithm its own copy if you want to compare them.
 *
 * Algorithm      Best        Average     Worst       Extra space   Stable?
 * Bubble         O(n)        O(n^2)      O(n^2)      O(1)          yes
 * Selection      O(n^2)      O(n^2)      O(n^2)      O(1)          no
 * Insertion      O(n)        O(n^2)      O(n^2)      O(1)          yes
 * Merge          O(n log n)  O(n log n)  O(n log n)  O(n)          yes
 * Quick          O(n log n)  O(n log n)  O(n^2)      O(log n)*     no
 *   (* recursion stack; we pick the middle item as pivot to avoid slow cases on sorted data)
 */
public class Sorting {

    public static final String[] NAMES = {"Bubble Sort", "Selection Sort", "Insertion Sort", "Merge Sort", "Quick Sort"};

    /** Choose an algorithm by number: 1=Bubble, 2=Selection, 3=Insertion, 4=Merge, 5=Quick. */
    public static <T> void sortByChoice(int choice, T[] a, Comparator<T> c) {
        switch (choice) {
            case 1: bubbleSort(a, c); break;
            case 2: selectionSort(a, c); break;
            case 3: insertionSort(a, c); break;
            case 4: mergeSort(a, c); break;
            case 5: quickSort(a, c); break;
            default: throw new IllegalArgumentException("Choose a sorting algorithm from 1 to 5");
        }
    }

    // ---------------- Bubble Sort ----------------
    public static <T> void bubbleSort(T[] a, Comparator<T> c) {
        check(a, c);
        for (int pass = 0; pass < a.length - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < a.length - 1 - pass; i++) {
                if (c.compare(a[i], a[i + 1]) > 0) {
                    swap(a, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // already sorted, stop early
            }
        }
    }

    // ---------------- Selection Sort ----------------
    public static <T> void selectionSort(T[] a, Comparator<T> c) {
        check(a, c);
        for (int i = 0; i < a.length - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < a.length; j++) {
                if (c.compare(a[j], a[smallest]) < 0) {
                    smallest = j;
                }
            }
            swap(a, i, smallest);
        }
    }

    // ---------------- Insertion Sort ----------------
    public static <T> void insertionSort(T[] a, Comparator<T> c) {
        check(a, c);
        for (int i = 1; i < a.length; i++) {
            T key = a[i];
            int j = i - 1;
            while (j >= 0 && c.compare(a[j], key) > 0) {
                a[j + 1] = a[j]; // shift bigger items to the right
                j--;
            }
            a[j + 1] = key;
        }
    }

    // ---------------- Merge Sort ----------------
    public static <T> void mergeSort(T[] a, Comparator<T> c) {
        check(a, c);
        if (a.length < 2) {
            return;
        }
        T[] temp = a.clone(); // helper array used while merging
        mergeSortHelper(a, temp, 0, a.length - 1, c);
    }

    private static <T> void mergeSortHelper(T[] a, T[] temp, int low, int high, Comparator<T> c) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        mergeSortHelper(a, temp, low, mid, c);
        mergeSortHelper(a, temp, mid + 1, high, c);
        merge(a, temp, low, mid, high, c);
    }

    private static <T> void merge(T[] a, T[] temp, int low, int mid, int high, Comparator<T> c) {
        for (int i = low; i <= high; i++) {
            temp[i] = a[i];
        }
        int left = low;
        int right = mid + 1;
        int k = low;
        while (left <= mid && right <= high) {
            if (c.compare(temp[left], temp[right]) <= 0) {
                a[k++] = temp[left++];
            } else {
                a[k++] = temp[right++];
            }
        }
        while (left <= mid) {
            a[k++] = temp[left++];
        }
        while (right <= high) {
            a[k++] = temp[right++];
        }
    }

    // ---------------- Quick Sort ----------------
    public static <T> void quickSort(T[] a, Comparator<T> c) {
        check(a, c);
        quickSortHelper(a, 0, a.length - 1, c);
    }

    private static <T> void quickSortHelper(T[] a, int low, int high, Comparator<T> c) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(a, low, high, c);
        quickSortHelper(a, low, pivotIndex - 1, c);
        quickSortHelper(a, pivotIndex + 1, high, c);
    }

    private static <T> int partition(T[] a, int low, int high, Comparator<T> c) {
        int mid = low + (high - low) / 2;
        swap(a, mid, high);          // move the middle item to the end to use it as pivot
        T pivot = a[high];
        int boundary = low;          // everything before 'boundary' is smaller than the pivot
        for (int j = low; j < high; j++) {
            if (c.compare(a[j], pivot) < 0) {
                swap(a, boundary, j);
                boundary++;
            }
        }
        swap(a, boundary, high);     // put the pivot in its final place
        return boundary;
    }

    // ---------------- Helpers ----------------
    public static <T> boolean isSorted(T[] a, Comparator<T> c) {
        check(a, c);
        for (int i = 0; i < a.length - 1; i++) {
            if (c.compare(a[i], a[i + 1]) > 0) {
                return false;
            }
        }
        return true;
    }

    private static <T> void swap(T[] a, int i, int j) {
        T temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    private static <T> void check(T[] a, Comparator<T> c) {
        if (a == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (c == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
    }
}
