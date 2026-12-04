public class Tree {
    private int[] tree;
    private int n;

    public Tree(int[] a) {
        n = a.length;
        tree = new int[4 * n];
        build(a, 1, 0, n);
    }
    private void build(int[] a, int v, int l, int r) {
        if (r - l == 1) {
            tree[v] = a[l];
            return;
        }
        int mid = (l + r) / 2;
        build(a, 2 * v, l, mid);
        build(a, 2 * v + 1, mid, r);
        tree[v] = Math.min(tree[2 * v], tree[2 * v + 1]);
    }

    public int getMin(int i, int j) {
        return query(1, 0, n, i, j);
    }

    private int query(int v, int l, int r, int ql, int qr) {

        if (qr <= l || r <= ql) {
            return Integer.MAX_VALUE;
        }

        if (ql <= l && r <= qr) {
            return tree[v];
        }

        int mid = (l + r) / 2;
        int leftMin = query(2 * v, l, mid, ql, qr);
        int rightMin = query(2 * v + 1, mid, r, ql, qr);
        return Math.min(leftMin, rightMin);
    }
}