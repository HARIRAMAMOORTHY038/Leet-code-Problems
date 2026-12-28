class Solution {
    static StringBuffer base(int n,int i)
    {
        int temp=0;
        StringBuffer sb=new StringBuffer();
        while(n>=i)
        {
            temp=(n%i);
            sb.append((char)(temp+'0'));
            n/=i;
        }
        sb.append((char)(n+'0'));
        return sb;
    }
    static StringBuffer r(StringBuffer temp)
    {
       return temp.reverse();
    }
    static boolean pali(StringBuffer num,StringBuffer rev)
    {
        return (num.equals(rev));
    }
    public boolean isStrictlyPalindromic(int n) {
        boolean flg=true;
        for(int i=2;i<n-1;i++)
        {
            StringBuffer num=base(n,i);
            StringBuffer temp=new StringBuffer(num);
            StringBuffer rev= r(temp);
            flg= pali(num,rev);
            if(!flg) break;
        }
        return flg;
    }
}