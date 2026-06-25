package datastructures;

public class AVLTree<T extends Comparable<T>> {

    class Node {

        T data;
        Node left;
        Node right;
        int height;

        Node(T data) {
            this.data = data;
            height = 1;
        }
    }

    private Node root;

    private int height(Node node) {

        if (node == null)
            return 0;

        return node.height;
    }

    private int getBalance(Node node) {

        if (node == null)
            return 0;

        return height(node.left) - height(node.right);
    }

    private Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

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

        else
            return node;

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && data.compareTo(node.left.data) < 0)
            return rightRotate(node);

        // RR Rotation
        if (balance < -1 && data.compareTo(node.right.data) > 0)
            return leftRotate(node);

        // LR Rotation
        if (balance > 1 && data.compareTo(node.left.data) > 0) {

            node.left = leftRotate(node.left);

            return rightRotate(node);

        }

        // RL Rotation
        if (balance < -1 && data.compareTo(node.right.data) < 0) {

            node.right = rightRotate(node.right);

            return leftRotate(node);

        }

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

            if (node.left == null || node.right == null) {

                Node temp;

                if (node.left != null)
                    temp = node.left;
                else
                    temp = node.right;

                if (temp == null) {
                    node = null;
                } else {
                    node = temp;
                }

            } else {

                Node temp = minimum(node.right);

                node.data = temp.data;

                node.right = delete(node.right, temp.data);

            }

        }

        if (node == null)
            return null;

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        int balance = getBalance(node);

        // LL
        if (balance > 1 && getBalance(node.left) >= 0)
            return rightRotate(node);

        // LR
        if (balance > 1 && getBalance(node.left) < 0) {

            node.left = leftRotate(node.left);

            return rightRotate(node);

        }

        // RR
        if (balance < -1 && getBalance(node.right) <= 0)
            return leftRotate(node);

        // RL
        if (balance < -1 && getBalance(node.right) > 0) {

            node.right = rightRotate(node.right);

            return leftRotate(node);

        }

        return node;
    }

    private Node minimum(Node node) {

        while (node.left != null)
            node = node.left;

        return node;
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
}