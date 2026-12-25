class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        int min=nums[0];
        int max=nums[nums.length-1];
        Set<Integer> hs=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            hs.add(nums[i]);
        }
        List<Integer> l=new ArrayList<>();
        for(int i=min;i<max;i++)
        {
            if(!hs.contains(i))
            {
                l.add(i);
            }
        }
        return l;
    }
}