<h2><a href="https://leetcode.com/problems/longest-valid-subarray-with-missing-average/">4159. Longest Valid Subarray With Missing Average</a></h2><h3>Medium</h3><hr>
<p>A subarray is valid if its sum is divisible by its length and its average is not present among its elements. Return the maximum length of a valid subarray, or 0 if none exists.</p>

<p><strong>Approach:</strong> n is at most 1000, so fix the left end and expand the right end, keeping the running sum (long, since values reach 1e9) and a HashSet of the elements seen. Whenever sum % length == 0 and the average is not in the set, update the answer. Stop early when the remaining length cannot beat the current answer.</p>

<p><strong>Complexity:</strong> O(n^2) time, O(n) space.</p>
