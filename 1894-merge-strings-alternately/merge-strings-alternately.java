class Solution {
    public String mergeAlternately(String word1, String word2) {
        int l1=word1.length();
        int l2=word2.length();
        int n=word1.length()+word2.length();
        StringBuffer sb=new StringBuffer();
        int i=0;
        while(n!=0)
        {
            if (l1!=0)
            {
                sb.append(word1.charAt(i));
                l1--;
            }
            if(l2!=0)
            {
                sb.append(word2.charAt(i));
                l2--;
            }
            n--;
            i++;
        }
        String ans=new String(sb);
        return ans;
    }
}