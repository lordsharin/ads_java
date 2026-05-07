// Write C++/Java program -You have a business with several offices; you want to lease
// phone lines to connect them up with each other; and the phone company charges different
// amounts of money to connect different pairs of cities. You want a set of lines that connects
// all your offices with a minimum total cost. Solve the problem by suggesting appropriate
// data structures.
import java.util.Arrays;

public class OfficeNetwork {
    // Number of offices
    private static final int V = 5;

    // Method to find the office with the minimum cost that isn't visited yet
    int findMinOffice(int[] minCost, boolean[] visited) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < V; v++) {
            if (!visited[v] && minCost[v] < min) {
                min = minCost[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    // Solve for MST using Prim's Algorithm
    void connectOffices(int[][] graph) {
        int[] parent = new int[V];   // Array to store the final network structure
        int[] minCost = new int[V];  // Minimum cost to connect each office
        boolean[] visited = new boolean[V]; // Offices already in our network

        // Initialize all costs as Infinite
        Arrays.fill(minCost, Integer.MAX_VALUE);
        Arrays.fill(visited, false);

        // Start with the first office
        minCost[0] = 0;
        parent[0] = -1; // First node is always the root of MST

        for (int count = 0; count < V - 1; count++) {
            // Pick the minimum cost office not yet visited
            int u = findMinOffice(minCost, visited);
            visited[u] = true;

            // Update the cost of neighboring offices
            for (int v = 0; v < V; v++) {
                // Update only if there is a connection (graph[u][v] != 0),
                // the office isn't visited, and the new cost is cheaper
                if (graph[u][v] != 0 && !visited[v] && graph[u][v] < minCost[v]) {
                    parent[v] = u;
                    minCost[v] = graph[u][v];
                }
            }
        }

        printMST(parent, graph);
    }

    void printMST(int[] parent, int[][] graph) {
        int totalCost = 0;
        System.out.println("Office Connection -> Cost");
        for (int i = 1; i < V; i++) {
            System.out.println("Office " + parent[i] + " to Office " + i + " -> " + graph[i][parent[i]]);
            totalCost += graph[i][parent[i]];
        }
        System.out.println("Minimum Total Cost to connect all offices: " + totalCost);
    }

    public static void main(String[] args) {
        OfficeNetwork network = new OfficeNetwork();

        /* Connection costs between 5 offices (0 to 4)
           0 means no direct connection.
           Example: graph[0][1] = 2 means cost to connect office 0 and 1 is 2 units. */
        int[][] graph = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };

        network.connectOffices(graph);
    }
}