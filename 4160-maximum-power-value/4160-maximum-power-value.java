class Solution {
    public int maximumPowerValue(int n) {
        final long MOD = 1_000_000_007L;
        int bestX = n; // x = n, y = 0 gives 1
        double best = 0.0;
        for (int x = 1; x < n; x++) {
            double value = (n - x) * Math.log(x); // log of x^(n-x)
            if (value > best) {
                best = value;
                bestX = x;
            }
        }
        long result = 1;
        long base = bestX % MOD;
        int exp = n - bestX;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return (int) result;
    }
}
