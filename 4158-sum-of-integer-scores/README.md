<h2><a href="https://leetcode.com/problems/sum-of-integer-scores/">4158. Sum of Integer Scores</a></h2><h3>Easy</h3><hr>
<p>Score each number by adding every occurrence of each decimal digit that appears at least twice in it; digits appearing once add nothing. Return the total score over the array.</p>

<p><strong>Approach:</strong> Count the digits of each number (only 10 possible digits). For every digit with count at least 2, add digit x count to the answer.</p>

<p><strong>Complexity:</strong> O(n) time (at most 10 digits per number), O(1) space.</p>
