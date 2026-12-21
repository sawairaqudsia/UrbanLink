import java.util.ArrayList;

public class CityGraph {

    private ArrayList<Location> locations;
    private ArrayList<ArrayList<Integer>> adjacencyList;
    private int[][] adjacencyMatrix;

    public CityGraph(int capacity) {
        locations = new ArrayList<>();
        adjacencyList = new ArrayList<>();
        adjacencyMatrix = new int[capacity][capacity];
    }

    public void addLocation(Location location) {

        if (locations.size() >= adjacencyMatrix.length) {
            System.out.println("City capacity is full.");
            return;
        }

        if (getIndex(location.getName()) != -1) {
            System.out.println("Location already exists.");
            return;
        }

        locations.add(location);
        adjacencyList.add(new ArrayList<Integer>());
    }

    public int getIndex(String name) {

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).getName()
                    .equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

    public void addRoad(String from, String to, int distance) {

        int u = getIndex(from);
        int v = getIndex(to);

        if (u == -1 || v == -1 || u == v || distance <= 0) {
            System.out.println("Invalid road information.");
            return;
        }

        if (adjacencyMatrix[u][v] != 0) {
            System.out.println("Road already exists.");
            return;
        }

        adjacencyList.get(u).add(v);
        adjacencyList.get(v).add(u);

        adjacencyMatrix[u][v] = distance;
        adjacencyMatrix[v][u] = distance;

        System.out.println("Road added successfully.");
    }

    public void removeRoad(String from, String to) {

        int u = getIndex(from);
        int v = getIndex(to);

        if (u == -1 || v == -1 ||
                adjacencyMatrix[u][v] == 0) {
            System.out.println("Road not found.");
            return;
        }

        adjacencyList.get(u).remove(Integer.valueOf(v));
        adjacencyList.get(v).remove(Integer.valueOf(u));

        adjacencyMatrix[u][v] = 0;
        adjacencyMatrix[v][u] = 0;

        System.out.println("Road removed successfully.");
    }

    // Delete a location and all its connected roads
    public boolean deleteLocation(String name) {

        int index = getIndex(name);

        if (index == -1) {
            return false;
        }

        // Remove this location from every adjacency list
        for (int i = 0; i < adjacencyList.size(); i++) {
            adjacencyList.get(i).remove(Integer.valueOf(index));
        }

        // Remove its matrix row and column
        for (int i = 0; i < locations.size(); i++) {
            for (int j = 0; j < locations.size(); j++) {

                if (i == index || j == index) {
                    adjacencyMatrix[i][j] = 0;
                }
            }
        }

        // Shift indexes greater than the deleted index
        for (ArrayList<Integer> neighbors : adjacencyList) {

            for (int i = 0; i < neighbors.size(); i++) {

                int value = neighbors.get(i);

                if (value > index) {
                    neighbors.set(i, value - 1);
                }
            }
        }

        locations.remove(index);
        adjacencyList.remove(index);

        // Rebuild the matrix using the remaining locations
        int[][] updatedMatrix =
                new int[adjacencyMatrix.length][adjacencyMatrix.length];

        for (int i = 0; i < locations.size(); i++) {
            for (int j = 0; j < locations.size(); j++) {

                int oldI = i < index ? i : i + 1;
                int oldJ = j < index ? j : j + 1;

                updatedMatrix[i][j] =
                        adjacencyMatrix[oldI][oldJ];
            }
        }

        adjacencyMatrix = updatedMatrix;

        return true;
    }

    public void displayAdjacencyList() {

        System.out.println("\n--- ADJACENCY LIST ---");

        for (int i = 0; i < locations.size(); i++) {

            System.out.print(locations.get(i).getName() + " -> ");

            for (int vertex : adjacencyList.get(i)) {
                System.out.print(
                    locations.get(vertex).getName() + " "
                );
            }

            System.out.println();
        }
    }

    public void displayAdjacencyMatrix() {

        System.out.println("\n--- ADJACENCY MATRIX ---");

        for (int i = 0; i < locations.size(); i++) {

            for (int j = 0; j < locations.size(); j++) {
                System.out.printf("%5d", adjacencyMatrix[i][j]);
            }

            System.out.println();
        }
    }

    public ArrayList<Location> getLocations() {
        return locations;
    }

    public ArrayList<ArrayList<Integer>> getAdjacencyList() {
        return adjacencyList;
    }

    public int[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    public int getSize() {
        return locations.size();
    }
}