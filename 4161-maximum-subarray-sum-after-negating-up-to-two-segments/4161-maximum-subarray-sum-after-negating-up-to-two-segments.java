class Solution {
    private static final long INF = Long.MAX_VALUE / 4;

    // States: 0 = no segment started, 1 = one segment closed,
    // 2 = inside first segment, 3 = two segments closed, 4 = inside second segment.
    // A node stores a 5x5 min-plus transition matrix: best (minimum) total
    // sum of the chosen/negated elements, from each entry state to each exit state.
    public long[] maximumSum(int[] nums, int[][] queries) {
        int n = nums.length;
        int size = 1;
        while (size < n) size <<= 1;
        long[][] tree = new long[2 * size][];
        for (int i = 0; i < 2 * size; i++) tree[i] = identity();
        for (int i = 0; i < n; i++) tree[size + i] = leaf(nums[i]);
        for (int i = size - 1; i >= 1; i--) tree[i] = merge(tree[2 * i], tree[2 * i + 1]);

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];

        long[] ans = new long[queries.length];
        for (int qi = 0; qi < queries.length; qi++) {
            int l = queries[qi][0] + size;
            int r = queries[qi][1] + size;
            long[] left = identity();
            long[] right = identity();
            while (l <= r) {
                if ((l & 1) == 1) left = merge(left, tree[l++]);
                if ((r & 1) == 0) right = merge(tree[r--], right);
                l >>= 1;
                r >>= 1;
            }
            long[] m = merge(left, right);
            long best = INF;
            for (int j = 0; j < 5; j++) best = Math.min(best, m[j]); // start state 0
            if (best > 0) best = 0; // negating nothing is allowed
            long rangeSum = prefix[queries[qi][1] + 1] - prefix[queries[qi][0]];
            ans[qi] = rangeSum - 2 * best;
        }
        return ans;
    }

    private long[] identity() {
        long[] m = new long[25];
        for (int i = 0; i < 25; i++) m[i] = INF;
        for (int i = 0; i < 5; i++) m[i * 5 + i] = 0;
        return m;
    }

    private long[] leaf(int v) {
        long[] m = new long[25];
        for (int i = 0; i < 25; i++) m[i] = INF;
        m[0 * 5 + 0] = 0;   // skip, still no segment
        m[0 * 5 + 2] = v;   // start first segment
        m[1 * 5 + 1] = 0;   // skip after first segment
        m[1 * 5 + 4] = v;   // start second segment
        m[2 * 5 + 1] = 0;   // close first segment
        m[2 * 5 + 2] = v;   // continue first segment
        m[3 * 5 + 3] = 0;   // skip after second segment
        m[4 * 5 + 3] = 0;   // close second segment
        m[4 * 5 + 4] = v;   // continue second segment
        return m;
    }

    private long[] merge(long[] a, long[] b) {
        long[] c = new long[25];
        for (int i = 0; i < 25; i++) c[i] = INF;
        for (int i = 0; i < 5; i++) {
            for (int k = 0; k < 5; k++) {
                long aik = a[i * 5 + k];
                if (aik == INF) continue;
                for (int j = 0; j < 5; j++) {
                    long bkj = b[k * 5 + j];
                    if (bkj == INF) continue;
                    if (aik + bkj < c[i * 5 + j]) c[i * 5 + j] = aik + bkj;
                }
            }
        }
        return c;
    }
}
