// LeetCode Problem: Maximum Product Subarray
// Link: https://leetcode.com/problems/maximum-product-subarray/
// Difficulty: Medium
// Language: java

class Solution {
    public int maxProduct(int[] nums) {
        int minEndingHere = nums[0];
        int maxEndingHere = nums[0];

        int maxProduct = nums[0];

        for(int i = 1; i < nums.length; i++){
            int tempMax = maxEndingHere;
            int tempMin = minEndingHere;

            maxEndingHere = Math.max(nums[i], Math.max(tempMax * nums[i], tempMin * nums[i]));

            minEndingHere = Math.min(nums[i], Math.min( tempMax * nums[i], tempMin * nums[i]));

            maxProduct = Math.max(maxProduct, maxEndingHere);
            
        }
        return maxProduct;
    }
}