import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Client {
    String name;
    String phoneNumber;

    public Client(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
}

public class PhoneBookHash {
    private int size;
    private Client[] linearTable; // For Linear Probing
    private List<LinkedList<Client>> chainingTable; // For Chaining (No warning version)

    public PhoneBookHash(int size) {
        this.size = size;
        this.linearTable = new Client[size];
        
        // Initialize Chaining Table using ArrayList of LinkedLists
        this.chainingTable = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            chainingTable.add(new LinkedList<Client>());
        }
    }

    // Hash function
    private int hash(String key) {
        return Math.abs(key.hashCode()) % size;
    }

    // 1. Linear Probing Insert
    public void insertLinear(String name, String phone) {
        int index = hash(name);
        // Look for the next empty slot
        while (linearTable[index] != null) {
            index = (index + 1) % size;
        }
        linearTable[index] = new Client(name, phone);
    }

    // 2. Chaining Insert
    public void insertChaining(String name, String phone) {
        int index = hash(name);
        // Add to the list at that index
        chainingTable.get(index).add(new Client(name, phone));
    }

    // Search using Linear Probing and return comparison count
    public int searchLinear(String name) {
        int index = hash(name);
        int comparisons = 0;
        
        while (linearTable[index] != null) {
            comparisons++;
            if (linearTable[index].name.equals(name)) {
                return comparisons;
            }
            index = (index + 1) % size;
            if (comparisons >= size) break; // Table is full and name not found
        }
        return comparisons;
    }

    // Search using Chaining and return comparison count
    public int searchChaining(String name) {
        int index = hash(name);
        int comparisons = 0;
        
        // Get the specific bucket (list) for this hash
        LinkedList<Client> bucket = chainingTable.get(index);
        
        for (Client c : bucket) {
            comparisons++;
            if (c.name.equals(name)) {
                return comparisons;
            }
        }
        return comparisons;
    }

    public static void main(String[] args) {
        // Using a small size to force collisions and see performance difference
        int tableSize = 5;
        PhoneBookHash pb = new PhoneBookHash(tableSize);
        
        String[][] clients = {
            {"Alice", "101"}, 
            {"Bob", "202"}, 
            {"Charlie", "303"}, 
            {"David", "404"}, 
            {"Eve", "505"}
        };

        for (String[] c : clients) {
            pb.insertLinear(c[0], c[1]);
            pb.insertChaining(c[0], c[1]);
        }

        // Test search and compare comparisons
        String testName = "Eve";
        System.out.println("--- Comparison Report for '" + testName + "' ---");
        System.out.println("Linear Probing Comparisons: " + pb.searchLinear(testName));
        System.out.println("Chaining Comparisons:      " + pb.searchChaining(testName));
    }
}