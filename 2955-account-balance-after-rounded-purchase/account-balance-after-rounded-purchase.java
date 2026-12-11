class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int rem=purchaseAmount%10;
        int add=10-rem;
        int quo=purchaseAmount/10;
        if(rem>=5)
        {
            return (100-(purchaseAmount+add));
        }
        else
        {
            return (100-(purchaseAmount-rem));
        }
        
    }
}