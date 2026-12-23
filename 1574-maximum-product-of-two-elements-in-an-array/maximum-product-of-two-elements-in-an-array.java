class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n= nums.length;
        int n1=nums[n-2]-1;
        int n2=nums[n-1]-1;
        return n1*n2;
    }
}