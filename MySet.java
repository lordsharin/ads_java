// To create ADT that implements the "set" concept.a. Add (new Element) -Place a value into
// the set, b. Remove (element) Remove the value c. Contains (element) Return true if
// element is in collection,d. Size () Return number of values in collection Iterator () Return
// an iterator used to loop over collection, e. Intersection of two sets , f. Union of two sets,g.
// Difference between two sets,h. Subset
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MySet {
    private List<Integer> elements;

    // Constructor
    public MySet() {
        elements = new ArrayList<>();
    }

    // a. Add - Place a value into the set (only if it's not already there)
    public void add(int element) {
        if (!contains(element)) {
            elements.add(element);
        }
    }

    // b. Remove - Remove the value
    public void remove(int element) {
        // We use Integer.valueOf to remove the object, not the index
        elements.remove(Integer.valueOf(element));
    }

    // c. Contains - Return true if element is in collection
    public boolean contains(int element) {
        return elements.contains(element);
    }

    // d. Size - Return number of values
    public int size() {
        return elements.size();
    }

    // Iterator - Used to loop over collection
    public Iterator<Integer> iterator() {
        return elements.iterator();
    }

    // e. Intersection - Elements present in BOTH sets
    public MySet intersection(MySet otherSet) {
        MySet result = new MySet();
        for (int item : this.elements) {
            if (otherSet.contains(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // f. Union - All elements from both sets (no duplicates)
    public MySet union(MySet otherSet) {
        MySet result = new MySet();
        // Add all from this set
        for (int item : this.elements) {
            result.add(item);
        }
        // Add all from other set (add method handles uniqueness)
        for (int item : otherSet.elements) {
            result.add(item);
        }
        return result;
    }

    // g. Difference - Elements in this set but NOT in the other set
    public MySet difference(MySet otherSet) {
        MySet result = new MySet();
        for (int item : this.elements) {
            if (!otherSet.contains(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // h. Subset - Returns true if all elements of this set are in otherSet
    public boolean isSubset(MySet otherSet) {
        for (int item : this.elements) {
            if (!otherSet.contains(item)) {
                return false;
            }
        }
        return true;
    }

    // Helper method to print the set
    public void display() {
        System.out.println(elements.toString());
    }

    public static void main(String[] args) {
        MySet setA = new MySet();
        MySet setB = new MySet();

        // Adding elements
        setA.add(1); setA.add(2); setA.add(3);
        setB.add(3); setB.add(4); setB.add(5);

        System.out.print("Set A: "); setA.display();
        System.out.print("Set B: "); setB.display();

        // Intersection
        System.out.print("Intersection: ");
        setA.intersection(setB).display();

        // Union
        System.out.print("Union: ");
        setA.union(setB).display();

        // Difference (A - B)
        System.out.print("Difference (A-B): ");
        setA.difference(setB).display();

        // Subset check
        MySet setC = new MySet();
        setC.add(1);
        System.out.println("Is Set C {1} a subset of Set A? " + setC.isSubset(setA));
    }
}