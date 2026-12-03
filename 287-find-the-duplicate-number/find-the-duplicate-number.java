class Solution {
    public int findDuplicate(int[] nums) {
        Map<Integer,Integer> hm= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        int ans=-1;
        for(Map.Entry<Integer,Integer> es:hm.entrySet())
        {
            if(es.getValue()>1) ans=es.getKey();
        }
        return ans;
    }
}