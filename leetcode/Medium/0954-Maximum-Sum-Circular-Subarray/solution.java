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