class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> l= new ArrayList<>();
        int lft=0;
        int top=0;
        int rgt=matrix[0].length-1;
        int bot= matrix.length-1;
        while(top<=bot&&lft<=rgt)
        {
            for(int i=lft;i<=rgt;i++)
            {
                l.add(matrix[top][i]);
            }
            top++;
            for(int j=top;j<=bot;j++)
            {
                l.add(matrix[j][rgt]);
            }
            rgt--;
            if(top<=bot)
            {
            for(int k=rgt;k>=lft;k--)
            {
                l.add(matrix[bot][k]);
            }
            bot--;
            }
            if(lft<=rgt)
            {
                for(int m=bot;m>=top;m--)
                {
                    l.add(matrix[m][lft]);
                }
                lft++;
            }
        }
        return l;
    }
}













































        // int i=0;
        // int j=0;
        // if(matrix.length==1)
        // {
        //    int k=0; 
        //     for(int m=0;m<matrix[k].length;m++)
        //     {
        //      l.add(matrix[k][m]);
        //     }
        // }
        // else
        // {
        //     while(j<matrix[i].length)
        //     {
        //         l.add(matrix[i][j]);
        //         j++;
        //     }
        //     j-=1;
        //     i++;
        //     while(i<matrix.length)
        //     {
        //         l.add(matrix[i][j]);
        //         i++;
        //     }
        //     i-=1;
        //     j-=1;
        //     while(j>=0)
        //     {
        //         l.add(matrix[i][j]);
        //         j--;
        //     }
        //     j+=1;
        //     i-=1;
        //     while(i>0&&j<matrix[i].length-1)
        //     {
        //         l.add(matrix[i][j]);
        //         j++;
        //         i--;
        //     }
        // }
        //     return l;
//     }
// }