class Solution {
    public boolean isBalanced(String num) {
        int esum=0;
        int osum=0;
        for(int i=0;i<num.length();i++)
        {
            int n=num.charAt(i)-'0';
            if(i%2==0)
            {
              
                esum+=n;
            }
            else
            {
                osum+=n;
            }
        }
        return(esum==osum);
    }
}