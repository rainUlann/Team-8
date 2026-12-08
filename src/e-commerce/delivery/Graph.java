import java.util.ArrayList;

/**
 * The delivery map: locations are nodes, roads are edges with a distance in km.
 * Roads work both ways (undirected graph). Stored as an adjacency list.
 *
 * V = number of locations, E = number of roads
 *   BFS / DFS:        O(V + E) time, O(V) space
 *   shortestDistances (Dijkstra, simple array version): O(V^2) time, O(V) space
 */
public class Graph {

    public static final int UNREACHABLE = Integer.MAX_VALUE;

    private static class Edge {
        int to;
        int distance;

        Edge(int to, int distance) {
            this.to = to;
            this.distance = distance;
        }
    }

    private final ArrayList<String> names = new ArrayList<>();
    private final ArrayList<ArrayList<Edge>> adjacency = new ArrayList<>();

    public void addLocation(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Location name cannot be empty");
        }
        if (indexOf(name) != -1) {
            throw new IllegalArgumentException("Duplicate location: " + name);
        }
        names.add(name.trim());
        adjacency.add(new ArrayList<Edge>());
    }

    public void addRoad(String from, String to, int distance) {
        int a = requireIndex(from);
        int b = requireIndex(to);
        if (a == b) {
            throw new IllegalArgumentException("A road must connect two different locations");
        }
        if (distance <= 0) {
            throw new IllegalArgumentException("Road distance must be greater than 0");
        }
        for (Edge e : adjacency.get(a)) {
            if (e.to == b) {
                throw new IllegalArgumentException("Road already exists: " + from + " - " + to);
            }
        }
        adjacency.get(a).add(new Edge(b, distance));
        adjacency.get(b).add(new Edge(a, distance));
    }

    /** Position of the location (ignores upper/lower case), or -1 if it does not exist. */
    public int indexOf(String name) {
        if (name == null) {
            return -1;
        }
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equalsIgnoreCase(name.trim())) {
                return i;
            }
        }
        return -1;
    }

    public boolean hasLocation(String name) {
        return indexOf(name) != -1;
    }

    /** The official spelling of a location name. Throws if it does not exist. */
    public String canonicalName(String name) {
        return names.get(requireIndex(name));
    }

    public ArrayList<String> getLocations() {
        return new ArrayList<>(names);
    }

    public int size() {
        return names.size();
    }

    /** Text list of every location and its roads, for printing. */
    public String describe() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < names.size(); i++) {
            sb.append(names.get(i)).append(" -> ");
            if (adjacency.get(i).isEmpty()) {
                sb.append("(no roads)");
            }
            for (int k = 0; k < adjacency.get(i).size(); k++) {
                Edge e = adjacency.get(i).get(k);
                if (k > 0) {
                    sb.append(", ");
                }
                sb.append(names.get(e.to)).append(" (").append(e.distance).append(" km)");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /** Breadth-First Search: visits closest locations (fewest roads) first, using a queue. */
    public ArrayList<String> bfs(String start) {
        int s = requireIndex(start);
        boolean[] visited = new boolean[names.size()];
        CustomQueue<Integer> queue = new CustomQueue<>();
        ArrayList<String> order = new ArrayList<>();

        visited[s] = true;
        queue.enqueue(s);
        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            order.add(names.get(current));
            for (Edge e : adjacency.get(current)) {
                if (!visited[e.to]) {
                    visited[e.to] = true; // mark when added so it is never added twice
                    queue.enqueue(e.to);
                }
            }
        }
        return order;
    }

    /** Depth-First Search: goes as deep as possible before backing up, using a stack. */
    public ArrayList<String> dfs(String start) {
        int s = requireIndex(start);
        boolean[] visited = new boolean[names.size()];
        CustomStack<Integer> stack = new CustomStack<>();
        ArrayList<String> order = new ArrayList<>();

        stack.push(s);
        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (visited[current]) {
                continue;
            }
            visited[current] = true;
            order.add(names.get(current));
            // push in reverse so the FIRST road is explored first
            ArrayList<Edge> edges = adjacency.get(current);
            for (int k = edges.size() - 1; k >= 0; k--) {
                if (!visited[edges.get(k).to]) {
                    stack.push(edges.get(k).to);
                }
            }
        }
        return order;
    }

    /**
     * Shortest distance (km) from 'start' to every location (Dijkstra's algorithm).
     * Locations that cannot be reached get the value UNREACHABLE.
     * The result is indexed by location position (see indexOf).
     */
    public int[] shortestDistances(String start) {
        int s = requireIndex(start);
        int n = names.size();
        int[] dist = new int[n];
        boolean[] done = new boolean[n];
        for (int i = 0; i < n; i++) {
            dist[i] = UNREACHABLE;
        }
        dist[s] = 0;

        for (int round = 0; round < n; round++) {
            // pick the closest location we have not finished yet
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!done[i] && dist[i] != UNREACHABLE && (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }
            if (u == -1) {
                break; // everything left is unreachable
            }
            done[u] = true;
            for (Edge e : adjacency.get(u)) {
                int newDistance = dist[u] + e.distance;
                if (newDistance < dist[e.to]) {
                    dist[e.to] = newDistance;
                }
            }
        }
        return dist;
    }

    private int requireIndex(String name) {
        int index = indexOf(name);
        if (index == -1) {
            throw new IllegalArgumentException("Unknown location: " + name);
        }
        return index;
    }
}
