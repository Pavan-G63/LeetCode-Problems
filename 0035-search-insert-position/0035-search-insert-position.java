
class Solution 
{
    public int searchInsert(int[] nums, int target) 
    {
        int k=0;
        
        if(target<=nums[0]){
            return 0;
        }
        
     for(int i=0;i<nums.length-1;i++)
     {
        if(nums[i]==target){
            return i;
        }
        else if(target>nums[i] && target<nums[i+1]){
            return i+1;
        } 
        
     }  if(nums[nums.length - 1] == target)
            return nums.length - 1;

     
     return nums.length;  
    }
}

/*
class Solution {
    public int searchInsert(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            else if (nums[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return left;
    }
}

*/