package datastructures;

public class FenwickTree {

    private int[] bit;
    private int size;

    public FenwickTree(int size) {

        this.size = size;
        bit = new int[size + 1];

    }

    public void update(int index, int value) {

        index++;

        while (index <= size) {

            bit[index] += value;
            index += index & (-index);

        }

    }

    public int prefixSum(int index) {

        index++;

        int sum = 0;

        while (index > 0) {

            sum += bit[index];
            index -= index & (-index);

        }

        return sum;

    }

    public int rangeSum(int left, int right) {

        if (left == 0)
            return prefixSum(right);

        return prefixSum(right) - prefixSum(left - 1);

    }

    public void build(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            update(i, arr[i]);

        }

    }

    public void display() {

        System.out.println("\nFenwick Tree (BIT)");

        for (int i = 1; i <= size; i++) {

            System.out.print(bit[i] + " ");

        }

        System.out.println();

    }

}