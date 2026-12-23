class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int[] res= new int[2];
        int max=0;
        int ans=0;
        for(int i=0;i<mat.length;i++)
        {
            int sum=0;
            for(int j=0;j<mat[i].length;j++)
            {
                sum+=mat[i][j];
            }
            if(sum>max) 
            {
                ans=i;
                max=sum;
            }
        }
        res[0]=ans;
        res[1]=max;
        return res;
    }
}