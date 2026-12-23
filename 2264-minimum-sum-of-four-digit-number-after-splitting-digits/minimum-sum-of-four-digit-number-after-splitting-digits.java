class Solution {
    public int minimumSum(int num) {
        int[] dig=new int[4];
        for(int i=0;i<4;i++)
        {
            int ld=num%10;
            dig[i]=ld;
            num/=10;
        }
        Arrays.sort(dig);
        int n1=(dig[0]*10)+dig[3];
        int n2=(dig[1]*10)+dig[2];
        return n1+n2;
    }
}