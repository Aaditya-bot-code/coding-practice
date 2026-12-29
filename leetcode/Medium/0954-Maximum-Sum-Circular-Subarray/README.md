# Maximum Sum Circular Subarray

**Difficulty:** Medium  
**Topics:** Array, Divide and Conquer, Dynamic Programming, Queue, Monotonic Queue  
**LeetCode URL:** [Maximum Sum Circular Subarray](https://leetcode.com/problems/maximum-sum-circular-subarray/)

## Problem Description

<p>Given a <strong>circular integer array</strong> <code>nums</code> of length <code>n</code>, return <em>the maximum possible sum of a non-empty <strong>subarray</strong> of </em><code>nums</code>.</p>

<p>A <strong>circular array</strong> means the end of the array connects to the beginning of the array. Formally, the next element of <code>nums[i]</code> is <code>nums[(i + 1) % n]</code> and the previous element of <code>nums[i]</code> is <code>nums[(i - 1 + n) % n]</code>.</p>

<p>A <strong>subarray</strong> may only include each element of the fixed buffer <code>nums</code> at most once. Formally, for a subarray <code>nums[i], nums[i + 1], ..., nums[j]</code>, there does not exist <code>i &lt;= k1</code>, <code>k2 &lt;= j</code> with <code>k1 % n == k2 % n</code>.</p>

<p>&nbsp;</p>

## Examples

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong> nums = [1,-2,3,-2]
<strong>Output:</strong> 3
<strong>Explanation:</strong> Subarray [3] has maximum sum 3.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre>
<strong>Input:</strong> nums = [5,-3,5]
<strong>Output:</strong> 10
<strong>Explanation:</strong> Subarray [5,5] has maximum sum 5 + 5 = 10.
</pre>

<p><strong class="example">Example 3:</strong></p>

<pre>
<strong>Input:</strong> nums = [-3,-2,-3]
<strong>Output:</strong> -2
<strong>Explanation:</strong> Subarray [-2] has maximum sum -2.
</pre>

## Constraints

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>n == nums.length</code></li>
	<li><code>1 &lt;= n &lt;= 3 * 10<sup>4</sup></code></li>
	<li><code>-3 * 10<sup>4</sup> &lt;= nums[i] &lt;= 3 * 10<sup>4</sup></code></li>
</ul>

## Solution

```java
// LeetCode Problem: Maximum Sum Circular Subarray
// Link: https://leetcode.com/problems/maximum-sum-circular-subarray/
// Difficulty: Medium
// Language: java

class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxEndingHere = nums[0];
        int minEndingHere = nums[0];

        int minSum = nums[0];
        int maxSum = nums[0];

        int totalSum = nums[0];
        
        for(int i = 1; i < nums.length; i++){
            minEndingHere = Math.min(nums[i], minEndingHere + nums[i]);
            maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);
            if(minSum > minEndingHere){
                minSum = minEndingHere;
            }
            if(maxSum < maxEndingHere){
                maxSum = maxEndingHere;
            }
            totalSum += nums[i];
        }
        if(maxSum < 0){
            return maxSum;
        }
        return Math.max(maxSum, totalSum - minSum);

    }
}
```

---
<div align="center">

**🔄 Synced with [CommitSync](https://www.google.com/search?q=CommitSync+extension)**

*Automatically organized and synced by CommitSync.*

</div>
