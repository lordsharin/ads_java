// Write C++/Java program to Represent a given graph using adjacency matrix/list to
// perform DFS and using adjacency list to perform BFS. Use the map of the area around the
// college as the graph. Identify the prominent land marks as nodes and perform DFS and
// BFS on that.
import java.util.*;

public class CampusGraph {
    // We use a Map where the key is a landmark name 
    // and the value is a list of its neighboring landmarks
    private Map<String, LinkedList<String>> adjList;

    public CampusGraph() {
        adjList = new HashMap<>();
    }

    // Add a landmark to the campus map
    public void addLandmark(String name) {
        adjList.putIfAbsent(name, new LinkedList<>());
    }

    // Add a road (edge) between two landmarks (undirected)
    public void addRoad(String source, String destination) {
        addLandmark(source);
        addLandmark(destination);
        adjList.get(source).add(destination);
        adjList.get(destination).add(source);
    }

    // BFS: Breadth First Search (Level by Level)
    // Uses a Queue
    public void performBFS(String startNode) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        System.out.print("BFS Traversal: ");
        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " -> ");

            for (String neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println("End");
    }

    // DFS: Depth First Search (Goes deep into one path first)
    // Uses Recursion (which acts like a Stack)
    public void performDFS(String startNode) {
        Set<String> visited = new HashSet<>();
        System.out.print("DFS Traversal: ");
        dfsRecursive(startNode, visited);
        System.out.println("End");
    }

    private void dfsRecursive(String current, Set<String> visited) {
        visited.add(current);
        System.out.print(current + " -> ");

        for (String neighbor : adjList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {
        CampusGraph campus = new CampusGraph();

        // Defining the College Area Map
        campus.addRoad("Main Gate", "Admin Block");
        campus.addRoad("Main Gate", "Library");
        campus.addRoad("Admin Block", "Canteen");
        campus.addRoad("Library", "Auditorium");
        campus.addRoad("Canteen", "Hostel");
        campus.addRoad("Auditorium", "Hostel");

        System.out.println("Campus Landmarks Graph created.\n");
        
        // Starting traversals from the Main Gate
        campus.performBFS("Main Gate");
        campus.performDFS("Main Gate");
    }
}