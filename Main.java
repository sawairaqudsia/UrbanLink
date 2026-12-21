import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {

    private static Scanner input = new Scanner(System.in);

    private static LocationHashTable directory =
            new LocationHashTable(31);

    private static CityGraph graph = new CityGraph(100);

    private static NetworkAlgorithms algorithms;

    public static void main(String[] args) {

        loadCityData();

        algorithms = new NetworkAlgorithms(graph);

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("       URBANLINK SYSTEM");
            System.out.println("================================");
            System.out.println("1. Display Location Directory");
            System.out.println("2. Add Location");
            System.out.println("3. Search Location");
            System.out.println("4. Delete Location");
            System.out.println("5. Display Hash Table");
            System.out.println("6. Display City Map");
            System.out.println("7. Add Road");
            System.out.println("8. Remove Road");
            System.out.println("9. Busiest Junction");
            System.out.println("10. BFS");
            System.out.println("11. DFS");
            System.out.println("12. Disconnected Areas");
            System.out.println("13. Fewest Roads Path");
            System.out.println("14. Kruskal MST");
            System.out.println("15. Prim MST");
            System.out.println("16. Dijkstra Shortest Path");
            System.out.println("17. Nearest Hospital");
            System.out.println("18. Floyd-Warshall");
            System.out.println("19. Recommend Fire Station");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    displayLocations();
                    break;

                case 2:
                    addLocation();
                    break;

                case 3:
                    searchLocation();
                    break;

                case 4:
                    deleteLocation();
                    break;

                case 5:
                    directory.displayHashTable();
                    break;

                case 6:
                    graph.displayAdjacencyList();
                    graph.displayAdjacencyMatrix();
                    break;

                case 7:
                    addRoad();
                    break;

                case 8:
                    removeRoad();
                    break;

                case 9:
                    algorithms.busiestJunction();
                    break;

                case 10:
                    algorithms.BFS(
                            readName("Starting location: "));
                    break;

                case 11:
                    algorithms.DFS(
                            readName("Starting location: "));
                    break;

                case 12:
                    algorithms.findDisconnectedAreas();
                    break;

                case 13:
                    algorithms.fewestRoadsPath(
                            readName("From: "),
                            readName("To: "));
                    break;

                case 14:
                    algorithms.kruskalMST();
                    break;

                case 15:
                    algorithms.primMST();
                    break;

                case 16:
                    algorithms.dijkstra(
                            readName("From: "),
                            readName("To: "));
                    break;

                case 17:
                    algorithms.nearestHospital(
                            readName("Starting location: "));
                    break;

                case 18:
                    algorithms.floydWarshall();
                    break;

                case 19:
                    algorithms.recommendFireStation();
                    break;

                case 0:
                    System.out.println("UrbanLink closed.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // Load locations and roads from city.txt
    private static void loadCityData() {

        try {

            Scanner fileReader = new Scanner(new File("city.txt"));

            boolean readingLocations = false;
            boolean readingRoads = false;

            while (fileReader.hasNextLine()) {

                String line = fileReader.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                if (line.equalsIgnoreCase("LOCATIONS")) {
                    readingLocations = true;
                    readingRoads = false;
                    continue;
                }

                if (line.equalsIgnoreCase("ROADS")) {
                    readingLocations = false;
                    readingRoads = true;
                    continue;
                }

                String[] parts = line.split(",");

                if (readingLocations && parts.length == 2) {

                    String name = parts[0].trim();
                    String type = parts[1].trim();

                    if (directory.searchLocation(name) == null) {

                        Location location =
                                new Location(name, type);

                        directory.addLocation(location);
                        graph.addLocation(location);
                    }
                }

                else if (readingRoads && parts.length == 3) {

                    String from = parts[0].trim();
                    String to = parts[1].trim();

                    int distance =
                            Integer.parseInt(parts[2].trim());

                    graph.addRoad(from, to, distance);
                }
            }

            fileReader.close();

            System.out.println("\nCity file loaded successfully.");
            System.out.println("Total locations: " + graph.getSize());
        }

        catch (FileNotFoundException e) {
            System.out.println("ERROR: city.txt was not found.");
        }

        catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid road distance in city.txt.");
        }
    }

    // Display all locations
    private static void displayLocations() {

        System.out.println("\n--- LOCATION DIRECTORY ---");

        for (Location location : graph.getLocations()) {
            location.displayLocation();
            System.out.println("----------------");
        }
    }

    // Add a location
    private static void addLocation() {

        String name = readName("Enter location name: ");
        String type = readName("Enter location type: ");

        if (directory.searchLocation(name) != null) {
            System.out.println("Location already exists.");
            return;
        }

        Location location = new Location(name, type);

        directory.addLocation(location);
        graph.addLocation(location);
    }

    // Search a location
    private static void searchLocation() {

        String name = readName("Enter location name: ");

        Location location = directory.searchLocation(name);

        if (location == null) {
            System.out.println("Location not found.");
        }

        else {
            location.displayLocation();
        }
    }

    // Delete a location from both data structures
    private static void deleteLocation() {

        String name = readName("Enter location to delete: ");

        if (directory.searchLocation(name) == null) {
            System.out.println("Location not found.");
            return;
        }

        boolean deleted = graph.deleteLocation(name);

        if (deleted) {
            directory.deleteLocation(name);

            System.out.println(
                    "Location and its connected roads deleted successfully.");
        }

        else {
            System.out.println("Could not delete location from city graph.");
        }
    }

    // Add a road
    private static void addRoad() {

        String from = readName("From location: ");
        String to = readName("To location: ");
        int distance = readInt("Distance: ");

        graph.addRoad(from, to, distance);
    }

    // Remove a road
    private static void removeRoad() {

        String from = readName("From location: ");
        String to = readName("To location: ");

        graph.removeRoad(from, to);
    }

    // Read a location name
    private static String readName(String message) {

        System.out.print(message);

        return input.nextLine().trim();
    }

    // Read an integer safely
    private static int readInt() {
        return readInt("");
    }

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(
                        input.nextLine().trim());
            }

            catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}