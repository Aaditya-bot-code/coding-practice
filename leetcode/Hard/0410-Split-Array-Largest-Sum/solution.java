// LeetCode Problem: Split Array Largest Sum
// Link: https://leetcode.com/problems/split-array-largest-sum/
// Difficulty: Hard
// Language: java

class Solution {
    public int splitArray(int[] nums, int k) {
        int low = nums[0];
        for(int i = 1; i <nums.length; i++){
            if(low < nums[i]){
                low = nums[i];
            }
        }
        int high = 0;
        for(int num : nums){
            high += num;
        }
        int ans = high;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(isPossible(nums, k, mid)){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;

    }
    public boolean isPossible(int nums[], int k, int mid){
        int count = 1;
        int sum = 0;
        for(int i= 0; i < nums.length; i++){
            if(sum + nums[i] <= mid){
                sum += nums[i];
            }else{
                sum = nums[i];
                count++;
            }
        }
        return count<= k ;
    }
}