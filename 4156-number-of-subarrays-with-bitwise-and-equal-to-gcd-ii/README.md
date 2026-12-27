<h2><a href="https://leetcode.com/problems/number-of-subarrays-with-bitwise-and-equal-to-gcd-ii/">4156. Number of Subarrays With Bitwise AND Equal to GCD II</a></h2><h3>Hard</h3><hr>
<p>For each query `[l, r]`, count subarrays lying inside `nums[l..r]` whose bitwise AND equals their GCD.</p>

<p><strong>Approach:</strong> Offline, sorted by right end `r`. Maintain the same (AND, GCD) segments for subarrays ending at `r` as in part I; each good segment covers a contiguous range of start indices, so range-add +1 over those starts in a Fenwick tree (range add, range sum). A query `[l, r]` is then the range sum over starts in `[l, r]`, since every good subarray inside the query starts in that range and ends at or before `r`.</p>

<p><strong>Complexity:</strong> O((n + q) log n) time, O(n + q) space.</p>
