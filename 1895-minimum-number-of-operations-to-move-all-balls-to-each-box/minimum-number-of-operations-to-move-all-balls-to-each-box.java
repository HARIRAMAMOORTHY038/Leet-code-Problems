class Solution {
    public int[] minOperations(String boxes) {
        int n= boxes.length();
        int steps=0;
        int[] ans= new int[n];
        for(int i=0;i<n;i++,steps++)
        {
            
            for(int j=0;j<n;j++)
            {
                 char ch=boxes.charAt(j);
                 if(j==i) continue;
                if(ch=='1')
                {
                    ans[steps]=ans[steps]+Math.abs(j-i);
                }
            }
        }
        return ans;
    }
}