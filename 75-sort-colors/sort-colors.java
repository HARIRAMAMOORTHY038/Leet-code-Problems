class Solution {
    public void sortColors(int[] nums) {
        for(int i=0;i<nums.length;i++)
        {
            int last=nums.length-i-1;
            int max=nums[0];
            int ans=0;
        for(int j=0;j<=last;j++)
        {
            if(nums[j]>max)
            {   
                max=nums[j];
                ans=j;
            }
        }
            if(nums[ans]>nums[last])
            {
                int temp=nums[last];
                nums[last]=nums[ans];
                nums[ans]=temp;
            }
        
    }
}
}