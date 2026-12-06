
import java.util.LinkedList;
import java.util.Queue;

class Node<T> {
    T data;
    Node<T> left, right;

    Node(T data) {
        this.data = data;
    }
}

class BinaryTree<T> {
    Node<T> root;

    void preorder(Node<T> node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    void inorder(Node<T> node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    void postorder(Node<T> node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    void levelOrder(Node<T> node) {
        if (node == null) {
            System.out.println("Tree is empty");
            return;
        }

        Queue<Node<T>> queue = new LinkedList<>();
        queue.add(node);

        while (!queue.isEmpty()) {
            Node<T> current = queue.poll();
            System.out.print(current.data + " ");

            if (current.left != null)
                queue.add(current.left);

            if (current.right != null)
                queue.add(current.right);
        }
    }

    void displayAll() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }

        System.out.print("Preorder: ");
        preorder(root);

        System.out.print("\nInorder: ");
        inorder(root);

        System.out.print("\nPostorder: ");
        postorder(root);

        System.out.print("\nLevel Order: ");
        levelOrder(root);

        System.out.println();
    }
}

public class GenericBinaryTree {

    static BinaryTree<Integer> createNormalTree() {
        BinaryTree<Integer> tree = new BinaryTree<>();
        tree.root = new Node<>(10);
        tree.root.left = new Node<>(5);
        tree.root.right = new Node<>(20);
        return tree;
    }

    public static void main(String[] args) {

        System.out.println("GENERIC BINARY TREE TRAVERSALS");

        // TC01: Normal Tree
        System.out.println("\nTC01 - Normal Tree");
        BinaryTree<Integer> tree = createNormalTree();
        tree.displayAll();

        // TC02: Breadth First Search
        System.out.println("\nTC02 - Breadth First Search");
        System.out.print("Level Order: ");
        tree.levelOrder(tree.root);
        System.out.println();

        // TC03: Multi-level Tree
        System.out.println("\nTC03 - Multi-level Tree");
        BinaryTree<Integer> tree3 = new BinaryTree<>();
        tree3.root = new Node<>(10);
        tree3.root.left = new Node<>(5);
        tree3.root.right = new Node<>(20);
        tree3.root.left.left = new Node<>(2);
        tree3.root.left.right = new Node<>(8);
        tree3.displayAll();

        // TC04: Single Node Tree
        System.out.println("\nTC04 - Single Node Tree");
        BinaryTree<Integer> tree4 = new BinaryTree<>();
        tree4.root = new Node<>(100);
        tree4.displayAll();

        // TC05: Left Skewed Tree
        System.out.println("\nTC05 - Left Skewed Tree");
        BinaryTree<Integer> tree5 = new BinaryTree<>();
        tree5.root = new Node<>(30);
        tree5.root.left = new Node<>(20);
        tree5.root.left.left = new Node<>(10);
        tree5.displayAll();

        // TC06: Right Skewed Tree
        System.out.println("\nTC06 - Right Skewed Tree");
        BinaryTree<Integer> tree6 = new BinaryTree<>();
        tree6.root = new Node<>(10);
        tree6.root.right = new Node<>(20);
        tree6.root.right.right = new Node<>(30);
        tree6.displayAll();

        // TC07: Empty Tree
        System.out.println("\nTC07 - Empty Tree");
        BinaryTree<Integer> tree7 = new BinaryTree<>();
        tree7.displayAll();

        // TC08: Generic String Tree
        System.out.println("\nTC08 - Generic String Tree");
        BinaryTree<String> tree8 = new BinaryTree<>();
        tree8.root = new Node<>("M");
        tree8.root.left = new Node<>("B");
        tree8.root.right = new Node<>("X");
        tree8.displayAll();

        // TC09: Generic Character Tree
        System.out.println("\nTC09 - Generic Character Tree");
        BinaryTree<Character> tree9 = new BinaryTree<>();
        tree9.root = new Node<>('D');
        tree9.root.left = new Node<>('B');
        tree9.root.right = new Node<>('F');
        tree9.displayAll();

        // TC10: Full 7-Node Tree
        System.out.println("\nTC10 - Full 7-Node Tree");
        BinaryTree<Integer> tree10 = new BinaryTree<>();
        tree10.root = new Node<>(1);
        tree10.root.left = new Node<>(2);
        tree10.root.right = new Node<>(3);
        tree10.root.left.left = new Node<>(4);
        tree10.root.left.right = new Node<>(5);
        tree10.root.right.left = new Node<>(6);
        tree10.root.right.right = new Node<>(7);
        tree10.displayAll();
    }
}
