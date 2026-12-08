/** Tests for Graph: locations, roads, BFS, DFS and shortest distances. */
public class TestGraph extends TestHelper {

    public static void runAll() {
        section("Graph - building");
        Graph g = new Graph();
        check("new graph has no locations", g.size() == 0);
        for (String name : new String[]{"A", "B", "C", "D", "E", "F", "G"}) {
            g.addLocation(name);
        }
        g.addRoad("A", "B", 2);
        g.addRoad("A", "C", 5);
        g.addRoad("B", "D", 1);
        g.addRoad("B", "E", 3);
        g.addRoad("C", "F", 2);
        // G has no roads on purpose

        checkEquals("7 locations", 7, g.size());
        check("hasLocation ignores case", g.hasLocation("a"));
        check("unknown location", !g.hasLocation("Z"));
        checkEquals("canonicalName fixes spelling", "A", g.canonicalName("a"));

        expectException("duplicate location", IllegalArgumentException.class, () -> g.addLocation("a"));
        expectException("empty location name", IllegalArgumentException.class, () -> g.addLocation(" "));
        expectException("road to unknown location", IllegalArgumentException.class, () -> g.addRoad("A", "Z", 1));
        expectException("road with 0 distance", IllegalArgumentException.class, () -> g.addRoad("A", "D", 0));
        expectException("road from a place to itself", IllegalArgumentException.class, () -> g.addRoad("A", "A", 1));
        expectException("duplicate road", IllegalArgumentException.class, () -> g.addRoad("B", "A", 4));

        section("Graph - BFS and DFS");
        checkEquals("BFS from A (level by level)", "[A, B, C, D, E, F]", g.bfs("A").toString());
        checkEquals("DFS from A (deep first)", "[A, B, D, E, C, F]", g.dfs("A").toString());
        checkEquals("BFS from D", "[D, B, A, E, C, F]", g.bfs("D").toString());
        checkEquals("BFS from isolated location", "[G]", g.bfs("G").toString());
        checkEquals("DFS from isolated location", "[G]", g.dfs("G").toString());
        checkEquals("BFS start name is case-insensitive", "[A, B, C, D, E, F]", g.bfs("a").toString());
        check("BFS never visits the unreachable location", !g.bfs("A").contains("G"));
        expectException("BFS from unknown location", IllegalArgumentException.class, () -> g.bfs("Z"));
        expectException("DFS from unknown location", IllegalArgumentException.class, () -> g.dfs("Z"));

        Graph empty = new Graph();
        expectException("BFS on empty graph", IllegalArgumentException.class, () -> empty.bfs("A"));

        Graph one = new Graph();
        one.addLocation("Solo");
        checkEquals("BFS on one-node graph", "[Solo]", one.bfs("Solo").toString());

        // A graph with a cycle must not loop forever
        Graph cycle = new Graph();
        cycle.addLocation("X");
        cycle.addLocation("Y");
        cycle.addLocation("Z");
        cycle.addRoad("X", "Y", 1);
        cycle.addRoad("Y", "Z", 1);
        cycle.addRoad("Z", "X", 1);
        checkEquals("BFS handles a cycle", "[X, Y, Z]", cycle.bfs("X").toString());
        checkEquals("DFS handles a cycle", "[X, Y, Z]", cycle.dfs("X").toString());

        section("Graph - shortest distances");
        Graph w = new Graph();
        w.addLocation("S");
        w.addLocation("M");
        w.addLocation("T");
        w.addLocation("Island");
        w.addRoad("S", "M", 1);
        w.addRoad("M", "T", 1);
        w.addRoad("S", "T", 5); // direct road is longer than going through M
        int[] d = w.shortestDistances("S");
        checkEquals("distance to itself is 0", 0, d[w.indexOf("S")]);
        checkEquals("shortest path uses the detour (1+1, not 5)", 2, d[w.indexOf("T")]);
        checkEquals("unreachable location", Graph.UNREACHABLE, d[w.indexOf("Island")]);
        expectException("distances from unknown location", IllegalArgumentException.class,
                () -> w.shortestDistances("Nowhere"));
    }
}
