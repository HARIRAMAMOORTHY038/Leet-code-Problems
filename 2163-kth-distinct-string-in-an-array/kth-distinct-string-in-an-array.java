class Solution {
    public String kthDistinct(String[] arr, int k) {
        int cnt=0;
        String ans=" ";
        for(int i=0;i<arr.length;i++)
        {
            boolean flag=true;
            for(int j=0;j<arr.length;j++)
            {
                if(i==j) continue;
                if(arr[i].equals(arr[j]))
                {
                    flag=false;
                    break;
                }
            }
            if(flag)
            {
                ans=arr[i];
                cnt++;
            }
            if(cnt==k)break;
        }
        if(cnt==k)
        return ans;
        else return "";
    }
}