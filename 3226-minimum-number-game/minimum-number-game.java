class Solution {
    public int[] numberGame(int[] nums) {
        int n= nums.length;
        Arrays.sort(nums);
        int[] res=new int[n];
        int ali=1;
        int bob=0;
        for(int i=1;i<n;i=i+2,bob=bob+2)
        {
            res[bob]=nums[i];
        }
        for(int i=0;i<n;i=i+2,ali=ali+2)
        {
            res[ali]=nums[i];
        }
        return res;
    }
}