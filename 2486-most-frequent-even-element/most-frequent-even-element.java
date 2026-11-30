class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer,Integer> hm= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%2==0)
            {
                hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
            }
        }
        if(hm.size()>0)
        {
        int max=Integer.MIN_VALUE;
        int val=Integer.MAX_VALUE;
        for(Map.Entry<Integer,Integer> es:hm.entrySet())
        {
            if(es.getValue()>max)
            {
                max=es.getValue();
                // if(es.getKey()<=val) val=es.getKey();
            }
        }
         for(Map.Entry<Integer,Integer> es:hm.entrySet())
        {
            if(es.getValue()==max)
            {
                 if(es.getKey()<=val) val=es.getKey();
            }
        }
        return val;
        }
        else
        {
            return -1;
        }
    }
}