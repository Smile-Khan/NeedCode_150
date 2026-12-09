class Solution {
    public int[][] kClosest(int[][] points, int k) {
        quickSelect(points, 0, points.length - 1, k);
        return Arrays.copyOfRange(points, 0, k);
    }

    private void quickSelect(int[][] pts, int lo, int hi, int k) {
        if (lo >= hi) return;
        int pivotIdx = lo + new Random().nextInt(hi - lo + 1);
        swap(pts, pivotIdx, hi);
        int pivotDist = dist(pts[hi]);
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (dist(pts[j]) <= pivotDist) swap(pts, i++, j);
        }
        swap(pts, i, hi);
        if (i == k) return;
        else if (i < k) quickSelect(pts, i + 1, hi, k);
        else quickSelect(pts, lo, i - 1, k);
    }

    private int dist(int[] p) { return p[0]*p[0] + p[1]*p[1]; }
    private void swap(int[][] a, int i, int j) {
        int[] t = a[i]; a[i] = a[j]; a[j] = t;
    }
}