package datastructures;

public class BST<T extends Comparable<T>> {

    class Node {

        T data;
        Node left;
        Node right;

        Node(T data) {
            this.data = data;
        }
    }

    private Node root;

    public void insert(T data) {
        root = insert(root, data);
    }

    private Node insert(Node node, T data) {

        if (node == null)
            return new Node(data);

        if (data.compareTo(node.data) < 0)
            node.left = insert(node.left, data);

        else if (data.compareTo(node.data) > 0)
            node.right = insert(node.right, data);

        return node;
    }

    public boolean search(T data) {
        return search(root, data);
    }

    private boolean search(Node node, T data) {

        if (node == null)
            return false;

        if (data.compareTo(node.data) == 0)
            return true;

        if (data.compareTo(node.data) < 0)
            return search(node.left, data);

        return search(node.right, data);
    }

    public void inorder() {
        inorder(root);
    }

    private void inorder(Node node) {

        if (node != null) {

            inorder(node.left);
            System.out.println(node.data);
            inorder(node.right);

        }
    }

    public void preorder() {
        preorder(root);
    }

    private void preorder(Node node) {

        if (node != null) {

            System.out.println(node.data);
            preorder(node.left);
            preorder(node.right);

        }
    }

    public void postorder() {
        postorder(root);
    }

    private void postorder(Node node) {

        if (node != null) {

            postorder(node.left);
            postorder(node.right);
            System.out.println(node.data);

        }
    }

    public void delete(T data) {
        root = delete(root, data);
    }

    private Node delete(Node node, T data) {

        if (node == null)
            return null;

        if (data.compareTo(node.data) < 0)
            node.left = delete(node.left, data);

        else if (data.compareTo(node.data) > 0)
            node.right = delete(node.right, data);

        else {

            if (node.left == null)
                return node.right;

            if (node.right == null)
                return node.left;

            Node temp = minimum(node.right);

            node.data = temp.data;

            node.right = delete(node.right, temp.data);

        }

        return node;
    }

    private Node minimum(Node node) {

        while (node.left != null)
            node = node.left;

        return node;
    }

}