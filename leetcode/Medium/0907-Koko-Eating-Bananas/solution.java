// LeetCode Problem: Koko Eating Bananas
// Link: https://leetcode.com/problems/koko-eating-bananas/
// Difficulty: Medium
// Language: java

class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = piles[0];

        for(int i = 1; i < piles.length; i++){
            if(right < piles[i]){
                right = piles[i];
            }
        }
        int ans = right;

        while(left <= right){
            int mid = left + (right - left) / 2;

            long hours = 0;
            for(int pile : piles){
                hours += (pile + mid - 1) / mid;
            }

            if(hours > h){
                left = mid  + 1;
            }else{
                ans = mid;
                right = mid - 1;
            }
        }
        return ans;
        
    }
}