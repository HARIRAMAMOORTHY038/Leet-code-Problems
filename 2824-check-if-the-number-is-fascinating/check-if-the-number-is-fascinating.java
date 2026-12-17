class Solution {
    public boolean isFascinating(int n) {
        int twn=2*n;
        int thn=3*n;
        int cnt=9;
        while(twn!=0)
        {
            n=n*10+(twn%10);
            twn/=10;
        }
         while(thn!=0)
        {
            n=n*10+(thn%10);
            thn/=10;
        }
        Set<Integer> hs=new HashSet<>();
        while(n!=0)
        {
            if(n%10!=0)
            hs.add(n%10);
            n/=10;
        }
        return(hs.size()==9);
    }
}