import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestValidSubarray(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int l = 0; l < n; l++) {
            if (n - l <= ans) break;
            long sum = 0;
            Set<Integer> seen = new HashSet<>();
            for (int r = l; r < n; r++) {
                sum += nums[r];
                seen.add(nums[r]);
                int len = r - l + 1;
                if (sum % len == 0) {
                    long avg = sum / len;
                    if (avg < Integer.MIN_VALUE || avg > Integer.MAX_VALUE
                            || !seen.contains((int) avg)) {
                        ans = Math.max(ans, len);
                    }
                }
            }
        }
        return ans;
    }
}
