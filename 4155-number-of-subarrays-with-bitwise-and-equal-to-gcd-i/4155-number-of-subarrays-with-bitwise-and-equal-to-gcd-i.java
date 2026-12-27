class Solution {
    public long countSubarrays(int[] nums) {
        // Segments of subarrays ending at the previous index, grouped by
        // (bitwise AND, GCD). As the start moves left, the AND only loses
        // bits (<= 31 distinct values) and the GCD only drops to a divisor
        // (few distinct values), so the number of segments stays small.
        int[] prevAnd = new int[128];
        int[] prevGcd = new int[128];
        int[] prevCnt = new int[128];
        int prevSize = 0;

        long ans = 0;
        for (int x : nums) {
            int[] curAnd = new int[128];
            int[] curGcd = new int[128];
            int[] curCnt = new int[128];
            int curSize = 0;

            curAnd[0] = x;
            curGcd[0] = x;
            curCnt[0] = 1;
            curSize = 1;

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

            for (int i = 0; i < curSize; i++) {
                if (curAnd[i] == curGcd[i]) ans += curCnt[i];
            }

            prevAnd = curAnd;
            prevGcd = curGcd;
            prevCnt = curCnt;
            prevSize = curSize;
        }
        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
}
