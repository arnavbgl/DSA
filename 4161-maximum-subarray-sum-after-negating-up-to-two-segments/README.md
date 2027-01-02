<h2><a href="https://leetcode.com/problems/maximum-subarray-sum-after-negating-up-to-two-segments/">4161. Maximum Subarray Sum After Negating up to Two Segments</a></h2><h3>Hard</h3><hr>
<p>For each query [l, r], independently negate at most two disjoint subarrays inside nums[l..r] to maximise the sum of that range, and return the maximum sum for every query.</p>

<p><strong>Approach:</strong> Negating a segment changes the range sum by -2 x (segment sum), so we need the minimum total sum of up to two disjoint subarrays in the range. Model scanning with 5 states (no segment / one closed / inside first / two closed / inside second); each position is a 5x5 min-plus transition matrix, and an iterative segment tree composes these matrices, so a query merges O(log n) matrices to get the best negated sum. Answer = range sum (prefix sums) - 2 x min(0, best).</p>

<p><strong>Complexity:</strong> O((n + q) log n) time with a small constant (5^3 per merge), O(n) space.</p>
