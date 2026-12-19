class Solution {
    public boolean isPerfectSquare(int num) {
        long ans=0;
        for(long i=1;(long)i*i<=num;i++)
        {
            ans=i;
        }
        long res=ans*ans;
        return(res==num);
    }
}