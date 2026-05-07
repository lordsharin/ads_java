// Write C++/Java program- There are flight paths between cities. If there is a flight between
// city A and city B then there is an edge between the cities. The cost of the edge can be the
// time that flight takes to reach city B from A or the amount of fuel used for the journey.
// Represent this as a graph. The node can be represented by airport name or name of the
// city. Use adjacency list representation of the graph or use adjacency matrix representation
// of the graph.
import java.util.*;

// 1. Class to represent the flight (Edge) and its cost
class Flight {
    String destination;
    int cost; // This can represent time (minutes) or fuel (liters)

    public Flight(String destination, int cost) {
        this.destination = destination;
        this.cost = cost;
    }
}

// 2. Class to represent the Flight Network
public class FlightGraph {
    // Map to store city name and its list of outgoing flights
    private Map<String, LinkedList<Flight>> adjList;

    public FlightGraph() {
        adjList = new HashMap<>();
    }

    // Add a city (Node) to the network
    public void addCity(String cityName) {
        adjList.putIfAbsent(cityName, new LinkedList<>());
    }

    // Add a flight path (Edge) between two cities
    public void addFlight(String source, String destination, int cost) {
        // Ensure both cities exist in our map
        addCity(source);
        addCity(destination);

        // Add the flight from source to destination
        adjList.get(source).add(new Flight(destination, cost));
        
        // Since flights usually go both ways, we add the reverse path too
        adjList.get(destination).add(new Flight(source, cost));
    }

    // Display the flight network
    public void displayNetwork() {
        System.out.println("--- Flight Network Representation (Adjacency List) ---");
        for (String city : adjList.keySet()) {
            System.out.print(city + " has flights to: ");
            LinkedList<Flight> flights = adjList.get(city);
            for (Flight f : flights) {
                System.out.print(f.destination + " (Cost: " + f.cost + ") | ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        FlightGraph graph = new FlightGraph();

        // Adding flight paths between cities with cost (e.g., time in minutes)
        graph.addFlight("Mumbai", "Delhi", 120);
        graph.addFlight("Mumbai", "Bangalore", 90);
        graph.addFlight("Delhi", "Kolkata", 130);
        graph.addFlight("Bangalore", "Delhi", 150);
        graph.addFlight("Kolkata", "Mumbai", 160);

        // Display the graph
        graph.displayNetwork();
    }
}