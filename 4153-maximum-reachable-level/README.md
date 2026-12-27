<h2><a href="https://leetcode.com/problems/maximum-reachable-level/">4153. Maximum Reachable Level</a></h2><h3>Easy</h3><hr>
<p>Starting from level `x` with `t` minutes, each step up costs `fastRate` below level 70 and `slowRate` from level 70 on, capped at level 100. Return the highest level reachable.</p>

<p><strong>Approach:</strong> Simulate level by level: pay the current step's cost while time remains and the level is below 100.</p>

<p><strong>Complexity:</strong> O(1) time (at most 99 steps), O(1) space.</p>
