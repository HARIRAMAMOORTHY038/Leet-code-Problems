class Solution {
    public int numberOfBeams(String[] bank) {
        int ans=0;
        int prev=0;
        for(int i=0;i<bank.length;i++)
        {
            int cur=0;
            for(int k=0;k<bank[i].length();k++)
            {
                if(bank[i].charAt(k)=='1')
                {
                    cur++;
                }
            }
           ans=ans+(prev*cur);
           if(cur!=0)prev=cur;
            
        }
        return ans;
    }
}