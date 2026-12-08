import java.util.Random;

/**
 * Compares the five sorting algorithms.
 *
 * Fair test rules:
 *  - Every algorithm gets an IDENTICAL COPY of the same input array.
 *  - Three input sizes (1,000 / 5,000 / 10,000) and three input conditions (random, sorted, reversed).
 *  - A short warm-up run happens first. Each time is the average of 3 runs, in milliseconds.
 *  - Random numbers use a fixed seed (42) so everyone gets the same input.
 */
public class Benchmark {

    public static final int[] SIZES = {1000, 5000, 10000};
    public static final String[] CONDITIONS = {"Random", "Already sorted", "Reversed"};
    private static final int RUNS = 3;

    public static void runSortBenchmark() {
        System.out.println("Input: Integer arrays, values 0-99999 (seed 42). Time = average of " + RUNS + " runs, in ms.");
        System.out.println("Each algorithm sorts its own identical copy of the same input.\n");

        // Warm-up: lets Java "get ready" so the first timings are not unfairly slow
        Integer[] warmUp = createInput("Random", 2000);
        for (int choice = 1; choice <= 5; choice++) {
            averageTime(choice, warmUp);
        }

        System.out.printf("%-15s %-7s", "Condition", "Size");
        for (String name : Sorting.NAMES) {
            System.out.printf("%16s", name);
        }
        System.out.println();

        for (String condition : CONDITIONS) {
            for (int size : SIZES) {
                Integer[] original = createInput(condition, size);
                System.out.printf("%-15s %-7d", condition, size);
                for (int choice = 1; choice <= 5; choice++) {
                    System.out.printf("%16.2f", averageTime(choice, original));
                }
                System.out.println();
            }
        }
    }

    public static Integer[] createInput(String condition, int size) {
        Random random = new Random(42);
        Integer[] data = new Integer[size];
        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(100000);
        }
        if (condition.equals("Already sorted")) {
            java.util.Arrays.sort(data);
        } else if (condition.equals("Reversed")) {
            java.util.Arrays.sort(data, java.util.Collections.reverseOrder());
        }
        return data;
    }

    private static double averageTime(int choice, Integer[] original) {
        java.util.Comparator<Integer> byValue = (a, b) -> Integer.compare(a, b);
        long totalNanos = 0;
        for (int run = 0; run < RUNS; run++) {
            Integer[] copy = original.clone(); // identical copy of the input
            long start = System.nanoTime();
            Sorting.sortByChoice(choice, copy, byValue);
            totalNanos += System.nanoTime() - start;
            if (!Sorting.isSorted(copy, byValue)) {
                throw new IllegalStateException(Sorting.NAMES[choice - 1] + " produced a wrong result!");
            }
        }
        return totalNanos / (double) RUNS / 1_000_000.0;
    }
}
