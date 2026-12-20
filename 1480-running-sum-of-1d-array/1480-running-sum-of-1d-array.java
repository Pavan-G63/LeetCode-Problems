class Solution {
    public int[] runningSum(int[] nums) 
    {
       for(int i=1;i<nums.length;i++)
       {
          nums[i]=nums[i]+nums[i-1];
       }
       return nums;
      /*
     int sum=0;
     while(nums>0)
     {
        for(int i=0;i<=nums.length()-1;i++)
        {
            for(int j=1;j<=nums.length()-1;j++)
            {
               sum[nums]+=nums[i]+nums[j];  
               sum[i]=sum[nums];
            }

        }
     }
     return sum[i];

     */



    }
}