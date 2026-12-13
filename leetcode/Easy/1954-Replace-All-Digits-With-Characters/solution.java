// LeetCode Problem: Replace All Digits with Characters
// Link: https://leetcode.com/problems/replace-all-digits-with-characters/
// Difficulty: Easy
// Language: java

class Solution {
    public String replaceDigits(String s) {
        char []arr = s.toCharArray();
        for(int  i = 1; i < arr.length; i +=2){
            int digit = arr[i] - '0';
            arr[i] = (char)(arr[i - 1] + digit);
        }
        String result = new String(arr);
        return result;
    }
}