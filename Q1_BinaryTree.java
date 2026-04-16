// NOTE: Source code is given afte this explaination 


// PROBLEM: Nodes at distance K from root
// I have to print all nodes which is exactly k distance away from root


// idea 
/*
I don’t search randomly.
You go through the tree + count steps

// I used recursion instead of BFS because it keeps the logic simple
// and directly tracks distance from root

1. Start from root
2. Carry a variable - current distance = 0
3 . Every recursive call - current distance would become + 1
4. if currentDistance == k i will print node

Reson y i have used recuresion:
So recursion naturally flows like: root -> children -? grandchildren
*/

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class Q1_BinaryTree {

    // Main logic function
    static void printNodesAtDistanceK(Node root, int k) {
        // I am starting distance from 0 (root level)
        findNodes(root, 0, k);
    }

    // Recursive helper
    static void findNodes(Node node, int currentDistance, int k) {

        // Base case: if node is null, stop
        if (node == null) {
            return;
        }

        // If we reached required distance
        if (currentDistance == k) {
            System.out.print(node.data + " ");
            return; // important: stop further traversal
        }

        // Go left subtree
        findNodes(node.left, currentDistance + 1, k);

        // Go right subtree
        findNodes(node.right, currentDistance + 1, k);
    }

    public static void main(String[] args) {

        // Building tree manually 
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(20);

        root.left.left = new Node(3);
        root.left.right = new Node(7);
        root.right.left = new Node(15);

        int k = 2;

        System.out.println("Nodes at distance " + k + " are:");
        printNodesAtDistanceK(root, k);
    }
}

// output = 3, 7, 15
