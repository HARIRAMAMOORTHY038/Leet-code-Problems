class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer,Integer> hm= new HashMap<>();
        int [] ans=new int[2];
        for(int i=1;i<=numbers.length;i++)
        {
            int dif=(target-numbers[i-1]);
            if(hm.containsKey(dif))
            {
             int j=hm.get(dif);
                ans[0]=i;
                ans[1]=j;
                break;
            }
             else
             {
                hm.put((numbers[i-1]),i);
             }
           
            
        }
        Arrays.sort(ans);
        return ans;
    }
}