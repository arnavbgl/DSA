<h2><a href="https://leetcode.com/problems/permutation-difference-between-two-strings-ii/">4154. Permutation Difference Between Two Strings II</a></h2><h3>Medium</h3><hr>
<p>Two anagram strings `s` and `t`: match each position in `s` to a distinct same-character position in `t`, minimising the sum of absolute index differences.</p>

<p><strong>Approach:</strong> Characters are independent. For one character, pairing the k-th occurrence in `s` with the k-th in `t` (order-preserving matching on a line) is optimal by an exchange argument, so sum those differences over all 26 letters.</p>

<p><strong>Complexity:</strong> O(n) time, O(n) space.</p>
