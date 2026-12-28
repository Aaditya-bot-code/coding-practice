// LeetCode Problem: Capacity To Ship Packages Within D Days
// Link: https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
// Difficulty: Medium
// Language: java

class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = weights[0];
        for(int weight : weights){
            low = Math.max(low, weight);
        }
        int high = 0;
        for(int i = 0; i < weights.length; i++){
            high += weights[i];
        }
        int ans = high;

        while(low<= high){
            int mid = low + (high - low) / 2;
            if(isPossible(weights, days, mid)){
                high = mid - 1;
                ans = mid;
            }else{
                low = mid + 1;
            }
        }
        return ans;

    }
    public boolean isPossible(int[] weights, int days, int capacity){
        int count = 1;
        int sum = 0;

        for(int i = 0; i < weights.length; i++){
            if(sum + weights[i] <= capacity){
                sum += weights[i];
            }else{
                sum = weights[i];
                count++;
            }
        }
        return count <= days;
    }

}