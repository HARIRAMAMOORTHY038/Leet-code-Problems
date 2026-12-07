class Solution {
    public int alternateDigitSum(int n) {
        int [] dig=Integer.toString(n).chars().map(c -> c-'0').toArray();
        int psum=0;
        int nsum=0;
        for(int i=0;i<dig.length;i++)
        {
            if(i%2==0)
            {
                psum+=dig[i];
            }
            else
            {
                nsum+=(dig[i]*-1);
            }
        }
        return(psum+nsum);
    }
}