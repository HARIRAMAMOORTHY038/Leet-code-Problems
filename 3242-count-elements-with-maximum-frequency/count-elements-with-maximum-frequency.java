class Solution {
    public int maxFrequencyElements(int[] nums) {
        int sum=0;
        Map<Integer,Integer> hm= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        int[] arr=new int[hm.size()];
        int i=0;
        for(int x:hm.values())
        {
            if(i<=hm.size())
            {
                arr[i]=x;
                i++;
            }
            else
            {
                break;
            }
        }
        Arrays.sort(arr);
        int max=arr[hm.size()-1];
        for(Map.Entry<Integer,Integer> es:hm.entrySet())
        {
            if(es.getValue()==max) sum+=max;
        }
        return sum;
    }
}