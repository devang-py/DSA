package BST;

public class AVLTrees {

    static class Node {
        int data, height;
        Node left, right;

        Node(int data) {
            this.data = data;
            height = 1;
        }
    }

    public static Node root;

    public static int height(Node root) {
        if (root == null) {
            return 0;
        }
        return root.height;
    }

    public static int getBalance(Node root) {
        if (root == null) {
            return 0;
        }
        return height(root.left) - height(root.right);
    }

    // A right rotation is used when an imbalance is heavy on the left.
    public static Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));
        return x;
    }

    // A left rotation is used when an imbalance is heavy on the right.
    public static Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));
        return y;
    }

    public static Node insert(Node root, int key) {
        // 1. Insert normally as in a Binary Search Tree.
        if (root == null) {
            return new Node(key);
        }

        if (key < root.data) {
            root.left = insert(root.left, key);
        } else if (key > root.data) {
            root.right = insert(root.right, key);
        } else {
            return root; // Duplicate keys are not inserted.
        }

        // 2. Update the height of every visited ancestor.
        root.height = 1 + Math.max(height(root.left), height(root.right));

        // 3. Find the first unbalanced ancestor.
        int bf = getBalance(root);

        // Left-Left case: key went twice into the left subtree.
        if (bf > 1 && key < root.left.data) {
            return rightRotate(root);
        }

        // Right-Right case: key went twice into the right subtree.
        if (bf < -1 && key > root.right.data) {
            return leftRotate(root);
        }

        // Left-Right case: left child, then right grandchild.
        if (bf > 1 && key > root.left.data) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right-Left case: right child, then left grandchild.
        if (bf < -1 && key < root.right.data) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    public static boolean search(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        }
        if (key < root.data) {
            return search(root.left, key);
        }
        return search(root.right, key);
    }

    public static Node minValueNode(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    public static Node delete(Node root, int key) {
        if (root == null) {
            return null;
        }

        // Search for the node using BST ordering.
        if (key < root.data) {
            root.left = delete(root.left, key);
        } else if (key > root.data) {
            root.right = delete(root.right, key);
        } else {
            // Case 1: no child. Case 2: one child.
            if (root.left == null || root.right == null) {
                Node child = (root.left != null) ? root.left : root.right;

                // Case 1: no children.
                if (child == null) {
                    root = null;
                } else {
                    // Case 2: replace the node with its only child.
                    root = child;
                }
            } else {
                // Case 3: two children.
                // Replace with the smallest value in the right subtree.
                Node successor = minValueNode(root.right);
                root.data = successor.data;
                root.right = delete(root.right, successor.data);
            }
        }

        if (root == null) {
            return null;
        }

        // Update height and rebalance like insertion.
        root.height = 1 + Math.max(height(root.left), height(root.right));
        int bf = getBalance(root);

        if (bf > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }
        if (bf > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }
        if (bf < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }
        if (bf < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        /*
         * Initial AVL build:
         *
         * insert(10) -> 10
         * insert(20) -> 10 -> 20
         * insert(30) -> right-right imbalance at 10
         *
         *              10                               20
         *                \       Left-Rotate(10)       /  \
         *                 20       ------------->      10   30
         *                   \
         *                    30
         *
         * insert(40) -> right subtree becomes heavy
         * insert(50) -> right-right imbalance at 30
         * insert(25) -> left-right imbalance at 20
         *
         * Final AVL tree formed by the demo:
         *
         *                    30
         *                   /  \
         *                 20    40
         *                /  \     \
         *               10   25    50
         */
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();

        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();

        root = delete(root, 10);
        root = delete(root, 30);

        System.out.print("After deletions: ");
        inorder(root);
        System.out.println();

        System.out.println("Search 25: " + search(root, 25));
        System.out.println("Search 10: " + search(root, 10));
        System.out.println("Balance factor of root: " + getBalance(root));
    }
}