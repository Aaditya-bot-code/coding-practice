// LeetCode Problem: Maximum Absolute Sum of Any Subarray
// Link: https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/
// Difficulty: Medium
// Language: java

class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxAbsoluteSum = Math.abs(nums[0]);

        int maxEndingHere = nums[0];
        int minEndingHere = nums[0];

        for(int i = 1; i < nums.length; i++){
            maxEndingHere = Math.max(maxEndingHere + nums[i], nums[i]);
            minEndingHere = Math.min(minEndingHere + nums[i], nums[i]);

            maxAbsoluteSum = Math.max(maxAbsoluteSum, Math.max(Math.abs(maxEndingHere), Math.abs(minEndingHere)));
        }

        return maxAbsoluteSum;

    }
}