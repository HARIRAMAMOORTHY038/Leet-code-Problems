class Solution {
    public int[][] sortMatrix(int[][] grid) {
       // int res[]=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[i].length;j++)
            {
                if(i<j)
                {
                     int c=grid.length-j;
                     int in=1;
                    if(j<grid.length-1)
                    {
                        while(c!=1)
                        {
                    if(grid[i+in][j+in]<grid[i][j])
                    {
                        int temp=grid[i][j];
                        grid[i][j]=grid[i+in][j+in];
                        grid[i+in][j+in]=temp;
                    }
                    c--;
                    in++;
                        }
                    }
                }
                else
                {
                    int cnt=grid.length-i;
                    int ind=1;
                    if(i<grid.length-1)
                    {
                        while(cnt!=1)
                        {
                       if(grid[i+ind][j+ind]>grid[i][j])
                    {
                        int temp=grid[i][j];
                        grid[i][j]=grid[i+ind][j+ind];
                        grid[i+ind][j+ind]=temp;
                    } 
                    ind++;
                    cnt--;
                        }
                    }
                }
            }
        }
        return grid;
    }
}