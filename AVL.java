class ReceiptNode {
    long timestamp;
    int height;
    ReceiptNode left, right;

    ReceiptNode(long timestamp) {
        this.timestamp = timestamp;
        this.height = 1;
    }
}

public class AVL {

    // Get height of node
    static int height(ReceiptNode node) {
        if (node == null)
            return 0;
        return node.height;
    }

    // Get maximum of two numbers
    static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Get balance factor
    static int getBalance(ReceiptNode node) {
        if (node == null)
            return 0;

        return height(node.left) - height(node.right);
    }

    // Right rotation
    static ReceiptNode rightRotate(ReceiptNode y) {

        ReceiptNode x = y.left;
        ReceiptNode T2 = x.right;

        // Rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left rotation
    static ReceiptNode leftRotate(ReceiptNode x) {

        ReceiptNode y = x.right;
        ReceiptNode T2 = y.left;

        // Rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Insert into AVL Tree
    static ReceiptNode insert(ReceiptNode node, long timestamp) {

        // Normal BST insertion
        if (node == null)
            return new ReceiptNode(timestamp);

        if (timestamp < node.timestamp)
            node.left = insert(node.left, timestamp);

        else if (timestamp > node.timestamp)
            node.right = insert(node.right, timestamp);

        else
            return node;

        // Update height
        node.height = 1 + max(height(node.left), height(node.right));

        // Get balance factor
        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && timestamp < node.left.timestamp)
            return rightRotate(node);

        // Right Right Case
        if (balance < -1 && timestamp > node.right.timestamp)
            return leftRotate(node);

        // Left Right Case
        if (balance > 1 && timestamp > node.left.timestamp) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && timestamp < node.right.timestamp) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Find oldest pending receipt (leftmost node)
    static ReceiptNode findOldestPending(ReceiptNode root) {

        ReceiptNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    // Inorder Traversal
    static void inorder(ReceiptNode root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.timestamp + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        ReceiptNode root = null;

        // Sample timestamps
        long receipts[] = {
            1001, 1002, 1003, 1004, 1005, 1006
        };

        // Insert receipts
        for (long time : receipts) {
            root = insert(root, time);
        }

        // Display AVL Tree
        System.out.println("Inorder Traversal of AVL Tree:");
        inorder(root);

        // Find oldest pending receipt
        ReceiptNode oldest = findOldestPending(root);

        System.out.println("\n\nOldest Pending Receipt Timestamp: "
                + oldest.timestamp);

        System.out.println("AVL Tree Height: " + height(root));

        System.out.println("Time Complexity:");
        System.out.println("Insertion = O(log n)");
        System.out.println("Search = O(log n)");
    }
}
