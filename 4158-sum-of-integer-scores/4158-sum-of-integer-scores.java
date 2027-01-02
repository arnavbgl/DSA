class Solution {
    public int scoresSum(int[] nums) {
        int total = 0;
        for (int num : nums) {
            int[] count = new int[10];
            int x = num;
            if (x == 0) count[0] = 1;
            while (x > 0) {
                count[x % 10]++;
                x /= 10;
            }
            for (int d = 0; d <= 9; d++) {
                if (count[d] >= 2) total += d * count[d];
            }
        }
        return total;
    }
}
