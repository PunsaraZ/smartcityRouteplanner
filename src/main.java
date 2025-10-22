import java.util.*;

public class Main {
    static Graph graph = new Graph();
    static TreeMap<Integer, Location> locations = new TreeMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Smart City Route Planner ---");
            System.out.println("1. Add Location");
            System.out.println("2. Remove Location");
            System.out.println("3. Add Road");
            System.out.println("4. Remove Road");
            System.out.println("5. Display All Connections");
            System.out.println("6. Display All Locations");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            switch (choice) {
            case 1:
                addLocation();
                break;
            case 2:
                removeLocation();
                break;
            case 3:
                addRoad();
                break;
            case 4:
                removeRoad();
                break;
            case 5:
                graph.displayAllConnections(locations);
                break;
            case 6:
                displayLocations();
                break;
            case 7:
                System.out.println("Goodbye!");
                return;
            default:
                System.out.println("Invalid choice!");
        }

        }
    }

    static void addLocation() {
        System.out.print("Enter location ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter location name: ");
        String name = sc.nextLine();
        Location loc = new Location(id, name);
        locations.put(id, loc);
        graph.addLocation(id);
        System.out.println("Location added successfully.");
    }

    static void removeLocation() {
        System.out.print("Enter location ID to remove: ");
        int id = sc.nextInt();
        if (locations.containsKey(id)) {
            locations.remove(id);
            graph.removeLocation(id);
            System.out.println("Location removed.");
        } else {
            System.out.println("No location found with that ID.");
        }
    }

    static void addRoad() {
        System.out.print("Enter from location ID: ");
        int from = sc.nextInt();
        System.out.print("Enter to location ID: ");
        int to = sc.nextInt();
        if (locations.containsKey(from) && locations.containsKey(to)) {
            graph.addRoad(from, to, 1.0);
            System.out.println("Road added.");
        } else {
            System.out.println("Error: one or both locations don't exist.");
        }
    }

    static void removeRoad() {
        System.out.print("Enter from location ID: ");
        int from = sc.nextInt();
        System.out.print("Enter to location ID: ");
        int to = sc.nextInt();
        graph.removeRoad(from, to);
        System.out.println("Road removed if existed.");
    }

    static void displayLocations() {
        System.out.println("All Locations (Tree Order):");
        for (Location l : locations.values()) {
            System.out.println(l);
        }
    }
}
