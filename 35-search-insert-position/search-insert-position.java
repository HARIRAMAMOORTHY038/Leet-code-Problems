class Solution {
    public int searchInsert(int[] nums, int target) {
       int low=0;
       int high=nums.length-1;
       while(low<=high)
       {
            int mid=low+(high-low)/2;
            if(nums[mid]==target)
            {
                return mid;
            }
            else if(target>nums[mid])
            {
                if(mid==high) return high+1;
                if(nums[mid+1]>target)
                {
                    return mid+1;
                }
                else
                {
                    low=mid+1;
                }
            }
            else if(target<nums[mid])
            {
                if(mid==0) return 0;
                if(nums[mid-1]<target)
                {
                    return mid;
                }
                else
                {
                    high=mid-1;
                }
            }
       }
       return 0;
    }
}