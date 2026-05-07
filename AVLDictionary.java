// SA Dictionary stores keywords and its meanings. Provide facility for adding new keywords,
// deleting keywords, updating values of any entry. Provide facility to display whole data
// sorted in ascending/ Descending order. Also find how many maximum comparisons may
// require for finding any keyword. Use Height balance tree and find the complexity for
// finding a keyword
class Node {
    String keyword, meaning;
    int height;
    Node left, right;

    Node(String k, String m) {
        keyword = k;
        meaning = m;
        height = 1;
    }
}

public class AVLDictionary {
    private Node root;

    // Get height of node
    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    // Get balance factor
    int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    // Right Rotate
    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    // Left Rotate
    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    // ADD / INSERT
    public void add(String keyword, String meaning) {
        root = insert(root, keyword, meaning);
    }

    private Node insert(Node node, String key, String val) {
        if (node == null) return new Node(key, val);

        if (key.compareToIgnoreCase(node.keyword) < 0)
            node.left = insert(node.left, key, val);
        else if (key.compareToIgnoreCase(node.keyword) > 0)
            node.right = insert(node.right, key, val);
        else return node; // Duplicate keys not allowed

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // Balancing Logic (4 Cases)
        if (balance > 1 && key.compareToIgnoreCase(node.left.keyword) < 0) return rightRotate(node);
        if (balance < -1 && key.compareToIgnoreCase(node.right.keyword) > 0) return leftRotate(node);
        if (balance > 1 && key.compareToIgnoreCase(node.left.keyword) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && key.compareToIgnoreCase(node.right.keyword) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    // UPDATE
    public void update(String key, String newVal) {
        Node found = search(root, key);
        if (found != null) found.meaning = newVal;
        else System.out.println("Keyword not found!");
    }

    private Node search(Node root, String key) {
        if (root == null || root.keyword.equalsIgnoreCase(key)) return root;
        if (key.compareToIgnoreCase(root.keyword) < 0) return search(root.left, key);
        return search(root.right, key);
    }

    // DISPLAY (Ascending = In-order)
    public void displayAsc(Node node) {
        if (node != null) {
            displayAsc(node.left);
            System.out.println(node.keyword + ": " + node.meaning);
            displayAsc(node.right);
        }
    }

    // DISPLAY (Descending = Reverse In-order)
    public void displayDesc(Node node) {
        if (node != null) {
            displayDesc(node.right);
            System.out.println(node.keyword + ": " + node.meaning);
            displayDesc(node.left);
        }
    }

    public static void main(String[] args) {
        AVLDictionary dict = new AVLDictionary();
        dict.add("Apple", "A fruit");
        dict.add("Zebra", "An animal");
        dict.add("Banana", "Yellow fruit");

        System.out.println("--- Ascending Order ---");
        dict.displayAsc(dict.root);

        System.out.println("\nUpdating Apple...");
        dict.update("Apple", "A crunchy red fruit");
        dict.displayAsc(dict.root);
    }
}