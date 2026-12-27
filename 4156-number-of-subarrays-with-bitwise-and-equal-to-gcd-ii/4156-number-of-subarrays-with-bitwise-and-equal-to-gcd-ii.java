import java.util.Arrays;

class Solution {
    public long[] countSubarrays(int[] nums, int[][] queries) {
        int n = nums.length;
        int q = queries.length;
        long[] ans = new long[q];

        // Answer queries offline sorted by right end r.
        // BIT over start index a stores how many good subarrays start at a
        // and end at or before the current r. For query [l, r], every good
        // subarray inside it has start in [l, r], and vice versa, so the
        // answer is the BIT range sum over [l, r].
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Integer.compare(queries[a][1], queries[b][1]));

        Fenwick bit = new Fenwick(n + 2);

        // Segments of subarrays ending at the previous index, grouped by
        // (bitwise AND, GCD); only O(log max) distinct segments exist.
        int[] prevAnd = new int[128];
        int[] prevGcd = new int[128];
        int[] prevCnt = new int[128];
        int prevSize = 0;

        int qi = 0;
        for (int r = 0; r < n; r++) {
            int x = nums[r];
            int[] curAnd = new int[128];
            int[] curGcd = new int[128];
            int[] curCnt = new int[128];
            int curSize = 1;
            curAnd[0] = x;
            curGcd[0] = x;
            curCnt[0] = 1;

            for (int i = 0; i < prevSize; i++) {
                int a = prevAnd[i] & x;
                int g = gcd(prevGcd[i], x);
                if (a == curAnd[curSize - 1] && g == curGcd[curSize - 1]) {
                    curCnt[curSize - 1] += prevCnt[i];
                } else {
                    curAnd[curSize] = a;
                    curGcd[curSize] = g;
                    curCnt[curSize] = prevCnt[i];
                    curSize++;
                }
            }

            // Segments are ordered from start = r moving left, so segment i
            // covers a contiguous range of starts. If it is good, add +1 to
            // every start in that range (range add, range sum query).
            int covered = 0; // starts already covered by earlier segments
            for (int i = 0; i < curSize; i++) {
                int startR = r - covered;
                int startL = startR - curCnt[i] + 1;
                if (curAnd[i] == curGcd[i]) {
                    bit.rangeAdd(startL + 1, startR + 1, 1); // 1-indexed
                }
                covered += curCnt[i];
            }

            prevAnd = curAnd;
            prevGcd = curGcd;
            prevCnt = curCnt;
            prevSize = curSize;

            while (qi < q && queries[order[qi]][1] == r) {
                int l = queries[order[qi]][0];
                ans[order[qi]] = bit.rangeSum(l + 1, r + 1);
                qi++;
            }
        }
        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    // Fenwick tree supporting range add and range sum.
    private static class Fenwick {
        private final int n;
        private final long[] b1;
        private final long[] b2;

        Fenwick(int n) {
            this.n = n;
            this.b1 = new long[n + 2];
            this.b2 = new long[n + 2];
        }

        private void add(long[] bit, int idx, long val) {
            for (; idx <= n; idx += idx & -idx) bit[idx] += val;
        }

        private long sum(long[] bit, int idx) {
            long s = 0;
            for (; idx > 0; idx -= idx & -idx) s += bit[idx];
            return s;
        }

        void rangeAdd(int l, int r, long v) {
            add(b1, l, v);
            add(b1, r + 1, -v);
            add(b2, l, v * (l - 1));
            add(b2, r + 1, -v * r);
        }

        private long prefixSum(int idx) {
            return sum(b1, idx) * idx - sum(b2, idx);
        }

        long rangeSum(int l, int r) {
            return prefixSum(r) - prefixSum(l - 1);
        }
    }
}
