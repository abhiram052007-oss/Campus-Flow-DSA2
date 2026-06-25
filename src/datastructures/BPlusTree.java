package datastructures;

import java.util.ArrayList;

public class BPlusTree<T> {

    private ArrayList<T> leafNodes;

    public BPlusTree() {
        leafNodes = new ArrayList<>();
    }

    public void insert(T value) {

        if (!leafNodes.contains(value)) {

            leafNodes.add(value);
            System.out.println(value + " inserted successfully.");

        } else {

            System.out.println(value + " already exists.");

        }

    }

    public boolean search(T value) {

        return leafNodes.contains(value);

    }

    public void delete(T value) {

        if (leafNodes.remove(value)) {

            System.out.println(value + " deleted successfully.");

        } else {

            System.out.println(value + " not found.");

        }

    }

    public void display() {

        System.out.println("\n========== B+ Tree Leaf Index ==========");

        if (leafNodes.isEmpty()) {

            System.out.println("No Records Found.");
            return;

        }

        for (T value : leafNodes) {

            System.out.println(value);

        }

    }

    public int size() {

        return leafNodes.size();

    }

    public boolean isEmpty() {

        return leafNodes.isEmpty();

    }

}