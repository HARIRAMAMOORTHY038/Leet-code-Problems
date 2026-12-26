class Solution {
    public int[][] diagonalSort(int[][] mat) {
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat[i].length;j++)
            {
                int ind=1;
                int r=i;
                int c=j;
                while(r!=mat.length-1&&c!=mat[i].length-1)
                {
                    if(mat[i+ind][j+ind]<mat[i][j])
                    {
                        int temp=mat[i+ind][j+ind];
                        mat[i+ind][j+ind]=mat[i][j];
                        mat[i][j]=temp;
                    }
                    ind++;
                    r++;
                    c++;
                }
            }
          
        }
          return mat;
    }
}