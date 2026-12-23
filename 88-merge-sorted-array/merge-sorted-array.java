class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int [] n1=Arrays.copyOfRange(nums1,0,m);
        int[] n2=Arrays.copyOfRange(nums2,0,n);
        int i=0;
        int j=0;
        int k=0;
        int [] res=new int[m+n];
        while(i<m&&j<n)
        {
            if(n1[i]<n2[j])
            {
                res[k]=n1[i];
                i++;
            }
            else
            {
                res[k]=n2[j];
                j++;
            }
            k++;
        }
        while(i<m)
        {
            res[k]=n1[i];
            i++;
            k++;
        }
        while(j<n)
        {
            res[k]=n2[j];
            j++;
            k++;
        }
        for(int x = 0; x < m+n; x++)
{
    nums1[x] = res[x];
}
    }
}