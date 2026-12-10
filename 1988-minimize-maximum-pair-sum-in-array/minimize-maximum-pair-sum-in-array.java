class Solution {
    public int minPairSum(int[] nums) {
        
        Arrays.sort(nums);
        int m =0;
        int a=0,b=nums.length-1;
        while(a<b){
            m = Math.max(m,nums[a]+nums[b]);
            a++;
            b--;
        }
        return m;
    }
}