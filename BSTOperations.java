// Beginning with an empty binary search tree, construct binary search tree by inserting the
// values in the order given. After constructing a binary tree -i. Insert new node, , ii. Find
// number of nodes in longest path from root, iii. Minimum data value found in the tree, iv.
// Change a tree so that the roles of the left and right pointers are swapped at every node, v.
// Search a value
class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class BSTOperations {
    Node root;

    public BSTOperations() {
        root = null;
    }

    // i. Insert new node
    public void insert(int data) {
        root = insertRecursive(root, data);
    }

    private Node insertRecursive(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (data < root.data) {
            root.left = insertRecursive(root.left, data);
        } else if (data > root.data) {
            root.right = insertRecursive(root.right, data);
        }
        return root;
    }

    // ii. Find number of nodes in longest path from root (Height)
    public int findHeight(Node node) {
        if (node == null) return 0;
        
        int leftHeight = findHeight(node.left);
        int rightHeight = findHeight(node.right);
        
        // Add 1 for the current node + the larger side
        return Math.max(leftHeight, rightHeight) + 1;
    }

    // iii. Minimum data value found in the tree
    public int findMin(Node node) {
        if (node == null) return -1;
        
        Node current = node;
        // The leftmost node is always the smallest in a BST
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    // iv. Swap left and right pointers (Mirror Image)
    public void swapPointers(Node node) {
        if (node == null) return;

        // Swap logic
        Node temp = node.left;
        node.left = node.right;
        node.right = temp;

        // Recursively swap for children
        swapPointers(node.left);
        swapPointers(node.right);
    }

    // v. Search a value
    public boolean search(Node node, int key) {
        if (node == null) return false;
        if (node.data == key) return true;

        if (key < node.data) {
            return search(node.left, key);
        } else {
            return search(node.right, key);
        }
    }

    // Helper: In-order traversal to see the tree (will be sorted)
    public void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    public static void main(String[] args) {
        BSTOperations bst = new BSTOperations();

        // Constructing BST with values
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            bst.insert(v);
        }

        System.out.print("Tree (In-order): ");
        bst.inorder(bst.root);

        System.out.println("\n\n1. Height (Longest Path): " + bst.findHeight(bst.root));
        System.out.println("2. Minimum Value: " + bst.findMin(bst.root));
        
        int key = 40;
        System.out.println("3. Search for " + key + ": " + (bst.search(bst.root, key) ? "Found" : "Not Found"));

        System.out.println("\n4. Swapping pointers (Mirroring tree)...");
        bst.swapPointers(bst.root);
        System.out.print("Tree after Swap (In-order): ");
        bst.inorder(bst.root);
    }
}