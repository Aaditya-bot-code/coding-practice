# K-Concatenation Maximum Sum

**Difficulty:** Medium  
**Topics:** Array, Dynamic Programming  
**LeetCode URL:** [K-Concatenation Maximum Sum](https://leetcode.com/problems/k-concatenation-maximum-sum/)

## Problem Description

<p>Given an integer array <code>arr</code> and an integer <code>k</code>, modify the array by repeating it <code>k</code> times.</p>

<p>For example, if <code>arr = [1, 2]</code> and <code>k = 3 </code>then the modified array will be <code>[1, 2, 1, 2, 1, 2]</code>.</p>

<p>Return the maximum sub-array sum in the modified array. Note that the length of the sub-array can be <code>0</code> and its sum in that case is <code>0</code>.</p>

<p>As the answer can be very large, return the answer <strong>modulo</strong> <code>10<sup>9</sup> + 7</code>.</p>

<p>&nbsp;</p>

## Examples

<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">arr = [1, 2], k = 3</span></p>

<p><strong>Output:</strong> <span class="example-io">9</span></p>

<p><strong>Explanation:</strong></p>

<p>The concatenated array is <code>[1, 2, 1, 2, 1, 2]</code>.</p>

<p>The maximum-sum subarray is the entire array, with sum 1 + 2 + 1 + 2 + 1 + 2 = 9.</p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">arr = [1, -2, 1], k = 5</span></p>

<p><strong>Output:</strong> <span class="example-io">2</span></p>

<p><strong>Explanation:</strong></p>

<p>The concatenated array is <code>[1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1, 1, -2, 1]</code>.</p>

<p>The maximum-sum subarray is <code>[1, 1]</code>, formed by the last element of one copy and the first element of the next copy, with sum 1 + 1 = 2.</p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">arr = [-1, -2], k = 7</span></p>

<p><strong>Output:</strong> <span class="example-io">0</span></p>

<p><strong>Explanation:</strong></p>

<p>Every element in the concatenated array is negative, so no subarray has a positive sum. Therefore, the maximum possible sum is 0.</p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= arr.length &lt;= 10<sup>5</sup></code></li>
	<li><code>1 &lt;= k &lt;= 10<sup>5</sup></code></li>
	<li><code>-10<sup>4</sup> &lt;= arr[i] &lt;= 10<sup>4</sup></code></li>
</ul>

## Constraints



## Solution

```java
// LeetCode Problem: K-Concatenation Maximum Sum
// Link: https://leetcode.com/problems/k-concatenation-maximum-sum/
// Difficulty: Medium
// Language: java

class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        int limit = (k == 1)? arr.length : 2 * arr.length;

        long maxEndingHere = 0;
        long maxSubarraySum = 0;

        for(int i = 0; i < limit; i++){
            int num = arr[i % arr.length];
            maxEndingHere = Math.max(maxEndingHere + num, num);

            maxSubarraySum = Math.max(maxEndingHere, maxSubarraySum); 
        }
        long answer = 0;
        if(k <= 2){
            answer = maxSubarraySum;
        }else{
            long totalSum = 0;
            long prefixSum = 0;
            long suffixSum = 0;

            long maxPrefixSum = 0;
            long maxSuffixSum = 0;

            for(int i = 0; i < arr.length; i++){
                totalSum += arr[i];

                prefixSum += arr[i];
                maxPrefixSum = Math.max(maxPrefixSum, prefixSum);
            }
            for(int i = arr.length - 1; i>= 0; i--){
                suffixSum += arr[i];
                maxSuffixSum = Math.max(maxSuffixSum, suffixSum);
            }
        
            answer = Math.max(maxSubarraySum, maxPrefixSum + Math.max(0L, (long)(k - 2) * totalSum) + maxSuffixSum);
        }
        return (int)(answer % 1_000_000_007);
    }
}
```

---
<div align="center">

**🔄 Synced with [CommitSync](https://www.google.com/search?q=CommitSync+extension)**

*Automatically organized and synced by CommitSync.*

</div>
