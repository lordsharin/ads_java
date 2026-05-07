// Implement a file compression algorithm that uses binary tree. Your program should Allow
// the user to compress and decompress messages containing alphabets using the standard
// Huffman algorithm for encoding and decoding.
import java.util.*;

// 1. Define the Node for the Huffman Tree
class HuffmanNode {
    char data;
    int frequency;
    HuffmanNode left, right;

    public HuffmanNode(char data, int frequency) {
        this.data = data;
        this.frequency = frequency;
        this.left = this.right = null;
    }
}

// Comparator to help the PriorityQueue sort nodes by frequency
class FrequencyComparator implements Comparator<HuffmanNode> {
    public int compare(HuffmanNode x, HuffmanNode y) {
        return x.frequency - y.frequency;
    }
}

public class HuffmanCompression {
    
    // Map to store character and its generated binary code
    static Map<Character, String> charToCode = new HashMap<>();
    static Map<String, Character> codeToChar = new HashMap<>();

    // 2. Build the Huffman Tree
    public static HuffmanNode buildTree(String text) {
        // Count frequencies of each character
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Priority Queue stores nodes sorted by lowest frequency
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(new FrequencyComparator());

        for (var entry : freqMap.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        // Combine nodes until only one root remains
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();

            // Create a parent node with sum of frequencies
            HuffmanNode parent = new HuffmanNode('-', left.frequency + right.frequency);
            parent.left = left;
            parent.right = right;
            pq.add(parent);
        }
        return pq.poll(); // The Root
    }

    // 3. Generate codes by traversing the tree (0 for left, 1 for right)
    public static void generateCodes(HuffmanNode root, String code) {
        if (root == null) return;

        // If it's a leaf node, it's a character
        if (root.left == null && root.right == null) {
            charToCode.put(root.data, code);
            codeToChar.put(code, root.data);
        }

        generateCodes(root.left, code + "0");
        generateCodes(root.right, code + "1");
    }

    // 4. COMPRESS: Turn text into binary string
    public static String compress(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(charToCode.get(c));
        }
        return sb.toString();
    }

    // 5. DECOMPRESS: Turn binary string back into text
    public static String decompress(String binaryString) {
        StringBuilder result = new StringBuilder();
        String temp = "";
        for (char bit : binaryString.toCharArray()) {
            temp += bit;
            if (codeToChar.containsKey(temp)) {
                result.append(codeToChar.get(temp));
                temp = ""; // Reset to find next character
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String message = "hello huffman";
        System.out.println("Original Message: " + message);

        // Process
        HuffmanNode root = buildTree(message);
        generateCodes(root, "");

        // Compress
        String compressed = compress(message);
        System.out.println("Compressed (Binary): " + compressed);

        // Decompress
        String decompressed = decompress(compressed);
        System.out.println("Decompressed: " + decompressed);

        // Show the bit-saving logic
        System.out.println("\n--- Huffman Codes ---");
        charToCode.forEach((k, v) -> System.out.println(k + " : " + v));
    }
}