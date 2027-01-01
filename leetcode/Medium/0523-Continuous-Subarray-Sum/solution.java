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
            if(k == 0){
                if(map.containsKey(prefixSum)){
                    if((i - map.get(prefixSum)) >= 2){
                        return true;
                    }
                }else{
                    map.put(prefixSum, i);
                }
                continue;
            }
            int remainder = prefixSum % k;
            if(map.containsKey(remainder)){
                if((i - map.get(remainder)) >= 2){
                    return true;
                }
            }else{
                map.put(remainder, i);
            }
        }
        return false;
    }
}