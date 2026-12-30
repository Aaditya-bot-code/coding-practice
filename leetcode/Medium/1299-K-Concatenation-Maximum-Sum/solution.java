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