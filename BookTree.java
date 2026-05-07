// A book consists of chapters, chapters consist of sections and sections consist of subsections.
// Construct a tree and print the nodes. Find the time and space requirements of your method
import java.util.ArrayList;
import java.util.List;

// 1. Define the Node class
class Node {
    String title;
    List<Node> children;

    public Node(String title) {
        this.title = title;
        this.children = new ArrayList<>();
    }

    // Method to add a child (Chapter, Section, or Subsection)
    public void addChild(Node child) {
        this.children.add(child);
    }
}

// 2. The BookTree Class
public class BookTree {
    Node root;

    public BookTree(String bookTitle) {
        root = new Node(bookTitle);
    }

    // Method to print the tree structure using recursion
    public void printNodes(Node node, String tab) {
        if (node == null) return;

        // Print current node title
        System.out.println(tab + "|-- " + node.title);

        // Recursively print all children with extra indentation
        for (Node child : node.children) {
            printNodes(child, tab + "    ");
        }
    }

    public static void main(String[] args) {
        // Constructing the Book Tree
        BookTree myBook = new BookTree("Java Programming");

        // Adding Chapters
        Node ch1 = new Node("Chapter 1: Introduction");
        Node ch2 = new Node("Chapter 2: Data Types");
        myBook.root.addChild(ch1);
        myBook.root.addChild(ch2);

        // Adding Sections to Chapter 1
        Node sec1_1 = new Node("Section 1.1: History of Java");
        Node sec1_2 = new Node("Section 1.2: Features");
        ch1.addChild(sec1_1);
        ch1.addChild(sec1_2);

        // Adding Subsections to Section 1.1
        sec1_1.addChild(new Node("Subsection 1.1.1: Oak Language"));
        sec1_1.addChild(new Node("Subsection 1.1.2: Green Project"));

        // Printing the Book
        System.out.println("Book Structure:");
        myBook.printNodes(myBook.root, "");
    }
}