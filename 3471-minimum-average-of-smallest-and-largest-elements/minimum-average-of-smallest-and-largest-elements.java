class Solution {
    public double minimumAverage(int[] nums) {
        List<Double> l=new ArrayList<>();
        Arrays.sort(nums);
        int st=0;
        int end=nums.length-1;
        while(st<end)
        {
            double ans=(double)(nums[st]+nums[end])/2;
            l.add(ans);
            st++;
            end--;
        }
        Collections.sort(l);
        return l.get(0);
    }
}