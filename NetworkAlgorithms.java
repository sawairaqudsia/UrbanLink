import java.util.*;

public class NetworkAlgorithms {

    private CityGraph graph;

    public NetworkAlgorithms(CityGraph graph) {
        this.graph = graph;
    }

    // 1. BFS - Breadth First Search
    public void BFS(String start) {

        int source = graph.getIndex(start);

        if (source == -1) {
            System.out.println("Location not found.");
            return;
        }

        boolean[] visited = new boolean[graph.getSize()];
        Queue<Integer> queue = new LinkedList<>();

        visited[source] = true;
        queue.add(source);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.print(
                graph.getLocations().get(current).getName() + " "
            );

            for (int next : graph.getAdjacencyList().get(current)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }

        System.out.println();
    }

    // 2. DFS - Depth First Search
    public void DFS(String start) {

        int source = graph.getIndex(start);

        if (source == -1) {
            System.out.println("Location not found.");
            return;
        }

        boolean[] visited = new boolean[graph.getSize()];

        System.out.print("DFS: ");
        dfsHelper(source, visited);
        System.out.println();
    }

    private void dfsHelper(int current, boolean[] visited) {

        visited[current] = true;

        System.out.print(
            graph.getLocations().get(current).getName() + " "
        );

        for (int next : graph.getAdjacencyList().get(current)) {
            if (!visited[next]) {
                dfsHelper(next, visited);
            }
        }
    }

    // 3. Find disconnected areas
    public void findDisconnectedAreas() {

        int n = graph.getSize();
        boolean[] visited = new boolean[n];
        int components = 0;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                components++;

                System.out.print("Area " + components + ": ");

                Queue<Integer> queue = new LinkedList<>();
                queue.add(i);
                visited[i] = true;

                while (!queue.isEmpty()) {

                    int current = queue.poll();

                    System.out.print(
                        graph.getLocations().get(current).getName() + " "
                    );

                    for (int next : graph.getAdjacencyList().get(current)) {

                        if (!visited[next]) {
                            visited[next] = true;
                            queue.add(next);
                        }
                    }
                }

                System.out.println();
            }
        }

        System.out.println("Total connected areas: " + components);
    }

    // 4. Fewest roads path using BFS
    public void fewestRoadsPath(String from, String to) {

        int source = graph.getIndex(from);
        int destination = graph.getIndex(to);

        if (source == -1 || destination == -1) {
            System.out.println("Location not found.");
            return;
        }

        int n = graph.getSize();
        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        visited[source] = true;
        queue.add(source);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == destination) {
                break;
            }

            for (int next : graph.getAdjacencyList().get(current)) {

                if (!visited[next]) {
                    visited[next] = true;
                    parent[next] = current;
                    queue.add(next);
                }
            }
        }

        if (!visited[destination]) {
            System.out.println("No path exists.");
            return;
        }

        printPath(parent, destination);
    }

    // Print a path
    private void printPath(int[] parent, int destination) {

        List<Integer> path = new ArrayList<>();

        int current = destination;

        while (current != -1) {
            path.add(current);
            current = parent[current];
        }

        Collections.reverse(path);

        System.out.print("Path: ");

        for (int i = 0; i < path.size(); i++) {

            System.out.print(
                graph.getLocations().get(path.get(i)).getName()
            );

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println(
            "\nNumber of roads: " + (path.size() - 1)
        );
    }

    // 5. Busiest junction
    public void busiestJunction() {

        int busiest = -1;
        int maximumRoads = -1;

        for (int i = 0; i < graph.getSize(); i++) {

            int roads = graph.getAdjacencyList().get(i).size();

            if (roads > maximumRoads) {
                maximumRoads = roads;
                busiest = i;
            }
        }

        if (busiest == -1) {
            System.out.println("No locations available.");
            return;
        }

        System.out.println(
            "Busiest Junction: " +
            graph.getLocations().get(busiest).getName()
        );

        System.out.println("Connected roads: " + maximumRoads);
    }

    // 6. Kruskal's Minimum Spanning Tree
    public void kruskalMST() {

        int n = graph.getSize();
        List<MinHeap.Edge> edges = new ArrayList<>();

        int[][] matrix = graph.getAdjacencyMatrix();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if (matrix[i][j] > 0) {
                    edges.add(
                        new MinHeap.Edge(i, j, matrix[i][j])
                    );
                }
            }
        }

        edges.sort(Comparator.comparingInt(e -> e.weight));

        DisjointSet ds = new DisjointSet(n);

        int total = 0;
        int selected = 0;

        System.out.println("\n--- KRUSKAL MST ---");

        for (MinHeap.Edge edge : edges) {

            if (ds.union(edge.source, edge.destination)) {

                System.out.println(
                    graph.getLocations().get(edge.source).getName()
                    + " - "
                    + graph.getLocations().get(edge.destination).getName()
                    + " : " + edge.weight
                );

                total += edge.weight;
                selected++;

                if (selected == n - 1) {
                    break;
                }
            }
        }

        if (selected != n - 1) {
            System.out.println("Graph is disconnected; no complete MST.");
        }

        System.out.println("Total cable length: " + total);
    }

    // 7. Prim's Minimum Spanning Tree using custom MinHeap
    public void primMST() {

        int n = graph.getSize();

        if (n == 0) {
            System.out.println("No locations available.");
            return;
        }

        boolean[] visited = new boolean[n];

        MinHeap heap = new MinHeap(Math.max(1, n * n));

        visited[0] = true;

        addEdgesToHeap(0, visited, heap);

        int total = 0;
        int selected = 0;

        System.out.println("\n--- PRIM MST ---");

        while (!heap.isEmpty() && selected < n - 1) {

            MinHeap.Edge edge = heap.extractMin();

            if (visited[edge.destination]) {
                continue;
            }

            visited[edge.destination] = true;

            System.out.println(
                graph.getLocations().get(edge.source).getName()
                + " - "
                + graph.getLocations().get(edge.destination).getName()
                + " : " + edge.weight
            );

            total += edge.weight;
            selected++;

            addEdgesToHeap(edge.destination, visited, heap);
        }

        if (selected != n - 1) {
            System.out.println("Graph is disconnected; no complete MST.");
        }

        System.out.println("Total cable length: " + total);
    }

    private void addEdgesToHeap(
            int current, boolean[] visited, MinHeap heap) {

        int[][] matrix = graph.getAdjacencyMatrix();

        for (int j = 0; j < graph.getSize(); j++) {

            if (matrix[current][j] > 0 && !visited[j]) {

                heap.insert(
                    new MinHeap.Edge(current, j, matrix[current][j])
                );
            }
        }
    }

    // 8. Dijkstra's shortest path
    public void dijkstra(String from, String to) {

        int source = graph.getIndex(from);
        int destination = graph.getIndex(to);

        if (source == -1 || destination == -1) {
            System.out.println("Location not found.");
            return;
        }

        int n = graph.getSize();
        int[] distance = new int[n];
        int[] parent = new int[n];

        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        distance[source] = 0;

        for (int count = 0; count < n; count++) {

            int u = -1;
            int minimum = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {

                if (!visited[i] && distance[i] < minimum) {
                    minimum = distance[i];
                    u = i;
                }
            }

            if (u == -1) {
                break;
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {

                int weight = graph.getAdjacencyMatrix()[u][v];

                if (!visited[v] && weight > 0
                        && distance[u] != Integer.MAX_VALUE
                        && distance[u] + weight < distance[v]) {

                    distance[v] = distance[u] + weight;
                    parent[v] = u;
                }
            }
        }

        if (distance[destination] == Integer.MAX_VALUE) {
            System.out.println("Destination is unreachable.");
            return;
        }

        System.out.println(
            "Shortest distance: " + distance[destination]
        );

        printPath(parent, destination);
    }

    // 9. Nearest hospital
    public void nearestHospital(String from) {

        int source = graph.getIndex(from);

        if (source == -1) {
            System.out.println("Starting location not found.");
            return;
        }

        int n = graph.getSize();
        int[] distance = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        distance[source] = 0;

        for (int count = 0; count < n; count++) {

            int u = -1;
            int minimum = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {

                if (!visited[i] && distance[i] < minimum) {
                    minimum = distance[i];
                    u = i;
                }
            }

            if (u == -1) {
                break;
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {

                int weight = graph.getAdjacencyMatrix()[u][v];

                if (!visited[v] && weight > 0
                        && distance[u] != Integer.MAX_VALUE
                        && distance[u] + weight < distance[v]) {

                    distance[v] = distance[u] + weight;
                    parent[v] = u;
                }
            }
        }

        int nearest = -1;

        for (int i = 0; i < n; i++) {

            if (graph.getLocations().get(i).getType()
                    .equalsIgnoreCase("Hospital")
                    && distance[i] != Integer.MAX_VALUE) {

                if (nearest == -1 || distance[i] < distance[nearest]) {
                    nearest = i;
                }
            }
        }

        if (nearest == -1) {
            System.out.println("No reachable hospital found.");
            return;
        }

        System.out.println(
            "Nearest Hospital: " +
            graph.getLocations().get(nearest).getName()
        );

        System.out.println("Distance: " + distance[nearest]);

        printPath(parent, nearest);
    }

    // 10. Floyd-Warshall all-pairs shortest paths
    public void floydWarshall() {

        int n = graph.getSize();

        int[][] distance = new int[n][n];
        int[][] next = new int[n][n];

        int[][] matrix = graph.getAdjacencyMatrix();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == j) {
                    distance[i][j] = 0;
                    next[i][j] = i;
                }

                else if (matrix[i][j] > 0) {
                    distance[i][j] = matrix[i][j];
                    next[i][j] = j;
                }

                else {
                    distance[i][j] = Integer.MAX_VALUE;
                    next[i][j] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (distance[i][k] != Integer.MAX_VALUE
                            && distance[k][j] != Integer.MAX_VALUE
                            && distance[i][k] + distance[k][j]
                            < distance[i][j]) {

                        distance[i][j] =
                            distance[i][k] + distance[k][j];

                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        System.out.println("\n--- FLOYD-WARSHALL DISTANCE TABLE ---");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (distance[i][j] == Integer.MAX_VALUE) {
                    System.out.printf("%8s", "INF");
                }

                else {
                    System.out.printf("%8d", distance[i][j]);
                }
            }

            System.out.println();
        }

        System.out.println("\nShortest paths are available for all pairs.");
    }

    // Recommend a fire station location
    public void recommendFireStation() {

        int n = graph.getSize();

        if (n == 0) {
            System.out.println("No locations available.");
            return;
        }

        int[][] distance = new int[n][n];
        int[][] matrix = graph.getAdjacencyMatrix();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == j) {
                    distance[i][j] = 0;
                }

                else if (matrix[i][j] > 0) {
                    distance[i][j] = matrix[i][j];
                }

                else {
                    distance[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (distance[i][k] != Integer.MAX_VALUE
                            && distance[k][j] != Integer.MAX_VALUE
                            && distance[i][k] + distance[k][j]
                            < distance[i][j]) {

                        distance[i][j] =
                            distance[i][k] + distance[k][j];
                    }
                }
            }
        }

        int bestLocation = -1;
        long bestTotal = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            long total = 0;
            boolean reachable = true;

            for (int j = 0; j < n; j++) {

                if (distance[i][j] == Integer.MAX_VALUE) {
                    reachable = false;
                    break;
                }

                total += distance[i][j];
            }

            if (reachable && total < bestTotal) {
                bestTotal = total;
                bestLocation = i;
            }
        }

        if (bestLocation == -1) {
            System.out.println(
                "No single location can reach every area."
            );
            return;
        }

        System.out.println(
            "Recommended Fire Station Location: " +
            graph.getLocations().get(bestLocation).getName()
        );

        System.out.println("Total distance to all locations: " + bestTotal);
    }
}