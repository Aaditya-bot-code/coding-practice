// LeetCode Problem: First Matching Character From Both Ends
// Link: https://leetcode.com/problems/first-matching-character-from-both-ends/
// Difficulty: Easy
// Language: java

class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length() - 1;
        while(left <= right){
            if(s.charAt(left) == s.charAt(right)){
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
}