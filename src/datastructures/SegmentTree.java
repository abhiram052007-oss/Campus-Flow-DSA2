package datastructures;

public class SegmentTree {

    private int[] tree;
    private int[] arr;
    private int n;

    public SegmentTree(int[] input) {

        n = input.length;
        arr = input.clone();
        tree = new int[4 * n];

        build(1, 0, n - 1);

    }

    private void build(int node, int start, int end) {

        if (start == end) {

            tree[node] = arr[start];
            return;

        }

        int mid = (start + end) / 2;

        build(2 * node, start, mid);
        build(2 * node + 1, mid + 1, end);

        tree[node] = tree[2 * node] + tree[2 * node + 1];

    }

    public void update(int index, int value) {

        update(1, 0, n - 1, index, value);

    }

    private void update(int node, int start, int end, int index, int value) {

        if (start == end) {

            arr[index] = value;
            tree[node] = value;
            return;

        }

        int mid = (start + end) / 2;

        if (index <= mid)
            update(2 * node, start, mid, index, value);
        else
            update(2 * node + 1, mid + 1, end, index, value);

        tree[node] = tree[2 * node] + tree[2 * node + 1];

    }

    public int rangeQuery(int left, int right) {

        return rangeQuery(1, 0, n - 1, left, right);

    }

    private int rangeQuery(int node, int start, int end, int left, int right) {

        if (right < start || left > end)
            return 0;

        if (left <= start && end <= right)
            return tree[node];

        int mid = (start + end) / 2;

        return rangeQuery(2 * node, start, mid, left, right)
                + rangeQuery(2 * node + 1, mid + 1, end, left, right);

    }

    public void display() {

        System.out.println("\nSegment Tree");

        for (int i = 1; i < 2 * n; i++) {

            if (tree[i] != 0)
                System.out.print(tree[i] + " ");

        }

        System.out.println();

    }

}