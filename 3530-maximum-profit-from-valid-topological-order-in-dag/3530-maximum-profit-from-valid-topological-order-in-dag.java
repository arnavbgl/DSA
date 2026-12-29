class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            prereq[edge[1]] |= 1 << edge[0];
        }
        int total = 1 << n;
        int[] dp = new int[total];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] < 0) continue;
            int position = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) != 0) continue;
                if ((prereq[v] & ~mask) != 0) continue;
                int next = mask | (1 << v);
                dp[next] = Math.max(dp[next], dp[mask] + score[v] * position);
            }
        }
        return dp[total - 1];
    }
}
