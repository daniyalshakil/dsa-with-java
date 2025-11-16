public class BinaryTreeTraversals {

    // Node class
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    Node root;

    // Preorder Traversal (Root, Left, Right)
    public void preorder(Node node) {
        if (node == null) return;

        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // Inorder Traversal (Left, Root, Right)
    public void inorder(Node node) {
        if (node == null) return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    // Postorder Traversal (Left, Right, Root)
    public void postorder(Node node) {
        if (node == null) return;

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // Test the Binary Tree
    public static void main(String[] args) {
        BinaryTreeTraversals bt = new BinaryTreeTraversals();

        /*
               10
              /  \
             20   30
            / \
           40  50
        */
        bt.root = new Node(10);
        bt.root.left = new Node(20);
        bt.root.right = new Node(30);
        bt.root.left.left = new Node(40);
        bt.root.left.right = new Node(50);

        System.out.print("Preorder: ");
        bt.preorder(bt.root);
        System.out.println();

        System.out.print("Inorder: ");
        bt.inorder(bt.root);
        System.out.println();

        System.out.print("Postorder: ");
        bt.postorder(bt.root);
        System.out.println();
    }
}

