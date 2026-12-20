class Solution {
    public int missingNumber(int[] nums) 
    {
       int n=nums.length;
       int acs_sum=0;
       int exp_sum=n*(n+1)/2;
       for(int num:nums)
       {
        acs_sum+=num;
       }

      return exp_sum-acs_sum;
    }
}