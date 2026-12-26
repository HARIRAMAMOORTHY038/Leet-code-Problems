class Solution {
    public int heightChecker(int[] heights) {
        int[] temp=Arrays.copyOfRange(heights,0,heights.length);
        Arrays.sort(heights);
        int cnt=0;
        for(int i=0;i<heights.length;i++)
        {
            if(temp[i]!=heights[i]) cnt++;
        }
        return cnt;
    }
}