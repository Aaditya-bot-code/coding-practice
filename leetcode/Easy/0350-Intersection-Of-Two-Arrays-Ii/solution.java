// LeetCode Problem: Intersection of Two Arrays II
// Link: https://leetcode.com/problems/intersection-of-two-arrays-ii/
// Difficulty: Easy
// Language: java

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        int k = 0;
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int i = 0; i< nums1.length; i++){
            freq.put(nums1[i], freq.getOrDefault(nums1[i], 0) + 1);
        }
        for(int i = 0; i < nums2.length; i++){
            if(freq.getOrDefault(nums2[i], 0) > 0){
                result[k] = nums2[i];
                k++;
                freq.put(nums2[i], freq.get(nums2[i]) - 1);
            }
        }
        return Arrays.copyOf(result, k);
    }
}