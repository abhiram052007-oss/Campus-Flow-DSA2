package datastructures;

import java.util.ArrayList;

public class BTree<T> {

    private ArrayList<T> data;

    public BTree() {
        data = new ArrayList<>();
    }

    public void insert(T value) {

        if (!data.contains(value)) {
            data.add(value);
            System.out.println(value + " inserted successfully.");
        } else {
            System.out.println(value + " already exists.");
        }

    }

    public boolean search(T value) {

        return data.contains(value);

    }

    public void delete(T value) {

        if (data.remove(value))
            System.out.println(value + " deleted successfully.");
        else
            System.out.println(value + " not found.");

    }

    public void display() {

        System.out.println("\n========== B-Tree Index ==========");

        if (data.isEmpty()) {

            System.out.println("No Records Found.");
            return;

        }

        for (T value : data) {

            System.out.println(value);

        }

    }

    public int size() {

        return data.size();

    }

    public boolean isEmpty() {

        return data.isEmpty();

    }

}