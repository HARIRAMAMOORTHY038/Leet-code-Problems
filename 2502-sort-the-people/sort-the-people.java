class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n=names.length;
        String[] res= new String[n];
        int k=0;
        int[] temp=Arrays.copyOfRange(heights,0,n);
        Arrays.sort(temp);
        for(int i=n-1;i>=0;i--)
        {
            for(int j=0;j<n;j++)
            {
                if(temp[i]==heights[j])
                {
                   res[n-1-i]=names[j];
                   break;
                }
            }
        }
        return res;
    }
}