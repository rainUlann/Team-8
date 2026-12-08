/**
 * A tiny test helper so we do not need to download JUnit.
 * check(...) prints PASS or FAIL, expectException(...) checks that bad input is rejected.
 */
public class TestHelper {

    public interface Action {
        void run() throws Exception;
    }

    private static int passed = 0;
    private static int failed = 0;

    public static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }

    public static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("  [PASS] " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name);
        }
    }

    public static void checkEquals(String name, Object expected, Object actual) {
        boolean same = (expected == null) ? actual == null : expected.equals(actual);
        if (same) {
            passed++;
            System.out.println("  [PASS] " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name + "  (expected: " + expected + ", actual: " + actual + ")");
        }
    }

    /** Passes only if running the action throws an exception of the given type. */
    public static void expectException(String name, Class<? extends Exception> type, Action action) {
        try {
            action.run();
            failed++;
            System.out.println("  [FAIL] " + name + "  (no exception was thrown)");
        } catch (Exception e) {
            if (type.isInstance(e)) {
                passed++;
                System.out.println("  [PASS] " + name);
            } else {
                failed++;
                System.out.println("  [FAIL] " + name + "  (wrong exception: " + e.getClass().getSimpleName() + ")");
            }
        }
    }

    public static int getFailed() {
        return failed;
    }

    public static void printSummary() {
        System.out.println("\n==================================");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
        System.out.println(failed == 0 ? "ALL TESTS PASSED" : "SOME TESTS FAILED");
        System.out.println("==================================");
    }
}
