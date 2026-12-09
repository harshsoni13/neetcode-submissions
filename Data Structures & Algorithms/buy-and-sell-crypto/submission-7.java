class Solution {
    public int maxProfit(int[] prices) {
    int n=prices.length;
    int buyPrices=prices[0];
    int max=0;
    for(int i=0;i<n;i++){
        max=Math.max(max,prices[i]-buyPrices);
        if(prices[i]<buyPrices){
            buyPrices=prices[i];
        }
    }
    return max;}
    }