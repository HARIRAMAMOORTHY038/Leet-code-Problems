class Solution {
    public boolean checkTwoChessboards(String c1, String c2) {
        int let1=c1.charAt(0)-'0';
        int val1=c1.charAt(1)-'0';
        int let2=c2.charAt(0)-'0';
        int val2=c2.charAt(1)-'0';
        if(let1%2==val1%2)
        {
            if(let2%2==val2%2)
            {
                return true;
            }
            else return false;
        }
        else
        {
            if(let2%2!=val2%2)
            {
                return true;
            }
            else return false;
        }
    }
}