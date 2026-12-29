// LeetCode Problem: 4Sum II
// Link: https://leetcode.com/problems/4sum-ii/
// Difficulty: Medium
// Language: java

class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for(int i : nums1){
            for(int j : nums2){
                int sum = i + j;
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }
        for(int k : nums3){
            for(int l : nums4){
                int target = -(k + l);
                count += map.getOrDefault(target, 0);
            }
        }
        return count;
    }
}