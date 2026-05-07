// Implement all the functions of a dictionary (ADT) using hashing and handle collisions
// using chaining with / without replacement.Data: Set of (key, value) pairs, Keys are
// mapped to values, Keys must be comparable,Keys must be unique. Standard Operations:
// Insert(key, value), Find(key), Delete(key)
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

// 1. Entry class to store Key-Value pairs
class Entry {
    String key;
    String value;

    Entry(String key, String value) {
        this.key = key;
        this.value = value;
    }
}

// 2. SimpleDictionary Class using Chaining
public class SimpleDictionary {
    private int size;
    // A List that holds LinkedLists (The "Chains")
    private List<LinkedList<Entry>> table;

    // Constructor to initialize the dictionary
    public SimpleDictionary(int capacity) {
        this.size = capacity;
        this.table = new ArrayList<>(capacity);
        
        // Create an empty LinkedList (bucket) for every slot in the table
        for (int i = 0; i < capacity; i++) {
            table.add(new LinkedList<Entry>());
        }
    }

    // Hash function to map a Key to an Index
    private int getHash(String key) {
        // hashCode() can be negative, so we use Math.abs()
        return Math.abs(key.hashCode()) % size;
    }

    // INSERT Operation
    public void insert(String key, String value) {
        int index = getHash(key);
        LinkedList<Entry> bucket = table.get(index);
        
        // Check if key already exists (Requirement: Keys must be unique)
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value; // Update value if key exists
                System.out.println("Updated: " + key);
                return;
            }
        }
        
        // If unique, add to the chain
        bucket.add(new Entry(key, value));
        System.out.println("Inserted: [" + key + " : " + value + "]");
    }

    // FIND Operation
    public String find(String key) {
        int index = getHash(key);
        LinkedList<Entry> bucket = table.get(index);
        
        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return "Not Found";
    }

    // DELETE Operation
    public void delete(String key) {
        int index = getHash(key);
        LinkedList<Entry> bucket = table.get(index);
        Entry toRemove = null;

        for (Entry entry : bucket) {
            if (entry.key.equals(key)) {
                toRemove = entry;
                break;
            }
        }

        if (toRemove != null) {
            bucket.remove(toRemove);
            System.out.println("Deleted key: " + key);
        } else {
            System.out.println("Key '" + key + "' not found. Nothing to delete.");
        }
    }

    // Main Method to test all functions
    public static void main(String[] args) {
        // Initialize dictionary with size 5
        SimpleDictionary dict = new SimpleDictionary(5);

        System.out.println("--- Testing Insert ---");
        dict.insert("Apple", "A sweet red fruit");
        dict.insert("Banana", "A long yellow fruit");
        dict.insert("Carrot", "An orange vegetable");
        dict.insert("Apple", "A green crunchy fruit"); // Testing update/uniqueness

        System.out.println("\n--- Testing Find ---");
        System.out.println("Find Apple: " + dict.find("Apple"));
        System.out.println("Find Banana: " + dict.find("Banana"));
        System.out.println("Find Dragonfruit: " + dict.find("Dragonfruit"));

        System.out.println("\n--- Testing Delete ---");
        dict.delete("Banana");
        System.out.println("Find Banana after delete: " + dict.find("Banana"));
        dict.delete("Zebra"); // Testing non-existent delete
    }
}