class Solution {
    public int[] getConcatenation(int[] nums) 
    {
       int n=nums.length;
       int[] ans=new int[2*n];
       for(int i=0;i<n;i++)
       {
        ans[i]=nums[i];
        ans[i+n]=nums[i];
       }
       return ans;
    }
}
     /*
      int i=0;
      for(int i=1;i<nums.length;i++)
      {
        int num[i]=nums[i];
      }  
      for(int j=1;j<nums.length;i++)
      {
        num[i]=nums[i];
      }
      return num;

      */
