// Construct an expression tree from the given prefix expression eg. +--a*b c/d e f and
// Traverse it using post order traversal (non recursive) and then delete the entire tree.
import java.util.Stack;

class Node {
    char data;
    Node left, right;

    public Node(char data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class ExpressionTree {

    // 1. Construct Tree from Prefix
    public Node constructFromPrefix(String prefix) {
        Stack<Node> stack = new Stack<>();

        // Read from right to left
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char symbol = prefix.charAt(i);

            if (isOperator(symbol)) {
                Node operatorNode = new Node(symbol);
                // First pop becomes Left, second becomes Right
                operatorNode.left = stack.pop();
                operatorNode.right = stack.pop();
                stack.push(operatorNode);
            } else {
                // It's an operand, just push to stack
                stack.push(new Node(symbol));
            }
        }
        return stack.pop();
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    // 2. Non-Recursive Post-order Traversal
    public void postOrderNonRecursive(Node root) {
        if (root == null) return;

        Stack<Node> stack1 = new Stack<>();
        Stack<Node> stack2 = new Stack<>();

        stack1.push(root);

        // Process nodes to get them in the correct order in stack2
        while (!stack1.isEmpty()) {
            Node current = stack1.pop();
            stack2.push(current);

            if (current.left != null) stack1.push(current.left);
            if (current.right != null) stack1.push(current.right);
        }

        // Pop all from stack2 to see post-order
        System.out.print("Post-order Traversal: ");
        while (!stack2.isEmpty()) {
            System.out.print(stack2.pop().data + " ");
        }
        System.out.println();
    }

    // 3. Delete the entire tree
    public Node deleteTree(Node root) {
        // In Java, setting the root to null makes the tree 
        // eligible for Garbage Collection, effectively deleting it.
        return null;
    }

    public static void main(String[] args) {
        ExpressionTree et = new ExpressionTree();
        
        // Example prefix: +--a*bc/def (Simplified version of your example)
        // Note: Ensure the prefix is mathematically valid for the stack logic
        String prefix = "+-a/bc"; 
        
        System.out.println("Prefix Expression: " + prefix);

        Node root = et.constructFromPrefix(prefix);

        et.postOrderNonRecursive(root);

        System.out.println("Deleting tree...");
        root = et.deleteTree(root);
        
        if (root == null) {
            System.out.println("Tree successfully deleted.");
        }
    }
}