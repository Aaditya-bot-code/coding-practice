// LeetCode Problem: Continuous Subarray Sum
// Link: https://leetcode.com/problems/continuous-subarray-sum/
// Difficulty: Medium
// Language: java

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int prefixSum = 0;
        for(int i = 0; i < nums.length; i++){
            prefixSum += nums[i];
            int key = (k == 0)? prefixSum : prefixSum % k;
            if(map.containsKey(key) && i - map.get(key) >= 2){
                return true;
            }
            map.putIfAbsent(key, i);
        }
        return false;
    }
}