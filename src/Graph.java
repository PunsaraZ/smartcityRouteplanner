import java.util.*;
import java.util.Map.Entry;

public class Graph {
    private Map<Integer, List<Road>> adj = new HashMap<>();

    public void addLocation(int id) {
        adj.putIfAbsent(id, new ArrayList<>());
    }

    public void removeLocation(int id) {
        adj.remove(id);
        for (List<Road> list : adj.values()) {
            list.removeIf(r -> r.getToId() == id);
        }
    }

    public void addRoad(int from, int to, double distance) {
        adj.putIfAbsent(from, new ArrayList<>());
        adj.putIfAbsent(to, new ArrayList<>());
        adj.get(from).add(new Road(from, to, distance));
        adj.get(to).add(new Road(to, from, distance)); // undirected
    }

    public void removeRoad(int from, int to) {
        List<Road> list = adj.get(from);
        if (list != null) list.removeIf(r -> r.getToId() == to);
        List<Road> rev = adj.get(to);
        if (rev != null) rev.removeIf(r -> r.getToId() == from);
    }

    public void displayAllConnections(Map<Integer, Location> locMap) {
        for (Entry<Integer, List<Road>> entry : adj.entrySet()) {
            System.out.print(locMap.get(entry.getKey()) + " -> ");
            for (Road r : entry.getValue()) {
                System.out.print(locMap.get(r.getToId()) + ", ");
            }
            System.out.println();
        }
    }
}
