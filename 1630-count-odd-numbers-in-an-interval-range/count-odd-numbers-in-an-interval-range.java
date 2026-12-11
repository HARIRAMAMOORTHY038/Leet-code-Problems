class Solution {
    public int countOdds(int low, int high) {
        int dif=high-low;
        int ans=0;
        if(high%2==0&&low%2==0) ans=dif/2;
        else ans=(dif/2)+1;
        return ans;
    }
}