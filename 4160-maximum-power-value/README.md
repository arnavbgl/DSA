<h2><a href="https://leetcode.com/problems/maximum-power-value/">4160. Maximum Power Value</a></h2><h3>Medium</h3><hr>
<p>For non-negative x and y with x + y = n, maximise x^y and return that maximum modulo 1e9 + 7.</p>

<p><strong>Approach:</strong> Comparing x^(n-x) directly overflows, so compare logarithms instead: (n - x) * ln(x) is increasing exactly when x^(n-x) is. Scan x = 1..n-1 keeping the x with the largest log value (x = n, y = 0 gives 1 as the fallback), then compute bestX^(n-bestX) modulo 1e9 + 7 with fast exponentiation. Note the maximum is chosen on the real value first, and only then reduced modulo MOD.</p>

<p><strong>Complexity:</strong> O(n) time, O(1) space.</p>
