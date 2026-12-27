<h2><a href="https://leetcode.com/problems/number-of-subarrays-with-bitwise-and-equal-to-gcd-i/">4155. Number of Subarrays With Bitwise AND Equal to GCD I</a></h2><h3>Medium</h3><hr>
<p>Count non-empty subarrays whose bitwise AND equals the GCD of their elements.</p>

<p><strong>Approach:</strong> Keep the subarrays ending at the previous index grouped into segments by their (AND, GCD) pair. Extending left, the AND only loses bits (at most 31 distinct values) and the GCD only drops to a divisor (few distinct values), so the segment count stays tiny. Extend every segment by the new element, merge equal neighbours, and add the counts of segments where AND equals GCD.</p>

<p><strong>Complexity:</strong> O(n log Amax) time, O(log Amax) space.</p>
