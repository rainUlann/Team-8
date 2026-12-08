import java.util.ArrayList;
import java.util.List;

/**
 * HEURISTIC delivery-stop ordering: the "Nearest Neighbor" method.
 *
 * How it works: start at the depot. Always drive to the closest stop that is not visited yet
 * (closest = shortest road distance, found with Graph.shortestDistances). Repeat until done.
 *
 * Time:  k stops -> k rounds, each round runs Dijkstra O(V^2)  =>  O(k * V^2)
 * Space: O(V + k)
 *
 * LIMITATIONS (be ready to explain these):
 *  1. It is greedy: a choice that looks best now can force a long drive later,
 *     so the route is NOT guaranteed to be the shortest. The best route needs checking
 *     all orders of stops (k! possibilities), which is far too slow for many stops.
 *  2. The result depends on the starting point and on how ties are broken.
 *  3. It ignores express urgency, delivery time windows, vehicle capacity and traffic.
 *  4. It does not return to the depot (we only plan the trip out).
 *  5. Stops that cannot be reached by road are skipped and reported separately.
 */
public class DeliveryPlanner {

    public static class RoutePlan {
        public final ArrayList<String> route = new ArrayList<>();       // depot first, then stops in order
        public final ArrayList<String> unreachable = new ArrayList<>(); // stops with no road to them
        public int totalDistance = 0;                                   // km
    }

    public static RoutePlan nearestNeighborRoute(Graph graph, String depot, List<String> stops) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }
        if (stops == null) {
            throw new IllegalArgumentException("Stops list cannot be null");
        }
        String start = graph.canonicalName(depot); // throws if the depot does not exist

        // Clean the stop list: fix spelling, remove duplicates, ignore the depot itself
        ArrayList<String> remaining = new ArrayList<>();
        for (String stop : stops) {
            String name = graph.canonicalName(stop); // throws if the stop does not exist
            if (!name.equals(start) && !remaining.contains(name)) {
                remaining.add(name);
            }
        }

        RoutePlan plan = new RoutePlan();
        plan.route.add(start);
        String current = start;

        while (!remaining.isEmpty()) {
            int[] dist = graph.shortestDistances(current);
            int bestIndex = -1;
            int bestDistance = Graph.UNREACHABLE;
            for (int i = 0; i < remaining.size(); i++) {
                int d = dist[graph.indexOf(remaining.get(i))];
                if (d < bestDistance) { // strict '<' means the earlier stop wins a tie
                    bestDistance = d;
                    bestIndex = i;
                }
            }
            if (bestIndex == -1) {
                plan.unreachable.addAll(remaining); // nothing left can be reached
                break;
            }
            current = remaining.remove(bestIndex);
            plan.route.add(current);
            plan.totalDistance += bestDistance;
        }
        return plan;
    }
}
