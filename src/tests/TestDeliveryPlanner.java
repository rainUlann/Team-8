import java.util.ArrayList;
import java.util.Arrays;

/** Tests for the Nearest Neighbor delivery heuristic. */
public class TestDeliveryPlanner extends TestHelper {

    private static Graph buildGraph() {
        Graph g = new Graph();
        for (String name : new String[]{"W", "A", "B", "C", "Z"}) {
            g.addLocation(name);
        }
        g.addRoad("W", "A", 2);
        g.addRoad("W", "B", 5);
        g.addRoad("A", "C", 1);
        g.addRoad("C", "B", 7);
        // Z has no roads
        return g;
    }

    public static void runAll() {
        section("DeliveryPlanner (nearest neighbor)");
        Graph g = buildGraph();

        // W->A = 2, A->C = 1, C->B = 7  => total 10
        DeliveryPlanner.RoutePlan plan = DeliveryPlanner.nearestNeighborRoute(g, "W", Arrays.asList("B", "C", "A"));
        checkEquals("always picks the closest stop next", "[W, A, C, B]", plan.route.toString());
        checkEquals("total distance", 10, plan.totalDistance);
        check("no unreachable stops", plan.unreachable.isEmpty());

        DeliveryPlanner.RoutePlan none = DeliveryPlanner.nearestNeighborRoute(g, "W", new ArrayList<String>());
        checkEquals("no stops: route is only the depot", "[W]", none.route.toString());
        checkEquals("no stops: distance 0", 0, none.totalDistance);

        DeliveryPlanner.RoutePlan one = DeliveryPlanner.nearestNeighborRoute(g, "W", Arrays.asList("B"));
        checkEquals("one stop", "[W, B]", one.route.toString());
        checkEquals("one stop distance", 5, one.totalDistance);

        DeliveryPlanner.RoutePlan dup = DeliveryPlanner.nearestNeighborRoute(g, "W", Arrays.asList("a", "A", "W"));
        checkEquals("duplicates and the depot are ignored", "[W, A]", dup.route.toString());

        DeliveryPlanner.RoutePlan cut = DeliveryPlanner.nearestNeighborRoute(g, "W", Arrays.asList("A", "Z"));
        checkEquals("reachable stop is still visited", "[W, A]", cut.route.toString());
        checkEquals("unreachable stop is reported", "[Z]", cut.unreachable.toString());

        expectException("unknown depot", IllegalArgumentException.class,
                () -> DeliveryPlanner.nearestNeighborRoute(g, "Nowhere", Arrays.asList("A")));
        expectException("unknown stop", IllegalArgumentException.class,
                () -> DeliveryPlanner.nearestNeighborRoute(g, "W", Arrays.asList("Nowhere")));
        expectException("null stops", IllegalArgumentException.class,
                () -> DeliveryPlanner.nearestNeighborRoute(g, "W", null));
        expectException("null graph", IllegalArgumentException.class,
                () -> DeliveryPlanner.nearestNeighborRoute(null, "W", Arrays.asList("A")));

        // Limitation demo: greedy is NOT always the best route.
        // Roads in a line:  B --2-- D(depot) --1-- A --2-- C
        // Greedy: D->A (1), then C is closer than B, so A->C (2), then C->B (5) = 8 km in total.
        // Better: D->B (2), B->A (3), A->C (2) = 7 km in total.
        Graph line = new Graph();
        for (String name : new String[]{"D", "A", "B", "C"}) {
            line.addLocation(name);
        }
        line.addRoad("D", "B", 2);
        line.addRoad("D", "A", 1);
        line.addRoad("A", "C", 2);
        DeliveryPlanner.RoutePlan greedy = DeliveryPlanner.nearestNeighborRoute(line, "D", Arrays.asList("A", "B", "C"));
        checkEquals("greedy route", "[D, A, C, B]", greedy.route.toString());
        checkEquals("greedy total distance", 8, greedy.totalDistance);

        int betterTotal = line.shortestDistances("D")[line.indexOf("B")]
                + line.shortestDistances("B")[line.indexOf("A")]
                + line.shortestDistances("A")[line.indexOf("C")];
        checkEquals("a different order (D,B,A,C) is shorter", 7, betterTotal);
        check("so the heuristic result is not always optimal", greedy.totalDistance > betterTotal);
    }
}
