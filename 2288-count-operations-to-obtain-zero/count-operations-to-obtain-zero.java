class Solution {
    public int countOperations(int num1, int num2) {
        if(num1==0||num2==0) return 0;
        int cnt=1;
        while(num1!=num2)
        {
            int a=Math.max(num1,num2);
            int b=Math.min(num1,num2);
            num1=a-b;
            num2=b;
            cnt++;
        }
        return cnt;
    }
}