/** Runs every test class. Run with: java -cp out RunAllTests */
public class RunAllTests {

    public static void main(String[] args) {
        TestLinkedList.runAll();
        TestStackAndQueue.runAll();
        TestMinHeap.runAll();
        TestBST.runAll();
        TestCatalog.runAll();
        TestSorting.runAll();
        TestSearching.runAll();
        TestCartAndOrders.runAll();
        TestRecommender.runAll();
        TestGraph.runAll();
        TestDeliveryPlanner.runAll();

        TestHelper.printSummary();
        System.exit(TestHelper.getFailed() == 0 ? 0 : 1);
    }
}
