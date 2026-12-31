// LeetCode Problem: Maximum Score Of Spliced Array
// Link: https://leetcode.com/problems/maximum-score-of-spliced-array/
// Difficulty: Hard
// Language: java

class Solution {
    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        int gain1 = kadane(nums1, nums2);
        int gain2 = kadane(nums2, nums1);

        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0; i < nums1.length; i++){
            sum1 += nums1[i];
            sum2 += nums2[i];
        }
        return Math.max(sum1 + gain1, sum2 + gain2);
    }
    private int kadane(int[] nums1, int[] nums2){
        int currentGain = 0;
        int maxGain = 0;
        for(int i = 0; i < nums1.length; i++){
            int gain = nums2[i] - nums1[i];

            currentGain = Math.max(0, currentGain + gain);
            maxGain = Math.max(maxGain, currentGain);
        }
        return maxGain;
    }
}