package LeetCode.Missing_Number;

// Problem Name : Missing Number
// URL : https://leetcode.com/problems/missing-number/

class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int max = 0;
        int actSum= 0;

        for(int x : nums){
            if(x > max){
                max = x;
            }
            else{
                max = n;
            }
            actSum += x;
        }
        int expSum= (max*(max+1)) / 2;

        return (expSum - actSum);
    }
}