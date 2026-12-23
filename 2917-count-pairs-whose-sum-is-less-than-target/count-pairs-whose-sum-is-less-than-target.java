class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);
        int cnt=0;
        //int low =0;
        for(int i=0;i<nums.size();i++)
        {
        int high=nums.size()-1;
        while(high>i)
        {
            if(nums.get(high)+nums.get(i)<target)
            cnt++;
            high--;
        }
        }
        return cnt;
        
    }
}