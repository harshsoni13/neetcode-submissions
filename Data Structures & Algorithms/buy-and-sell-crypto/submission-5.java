class Solution {
    public int maxProfit(int[] prices) {
     int n=prices.length;
     int max=0;
     int buyPrice=prices[0];
     for(int i=0;i<n;i++){
        max=Math.max(max,prices[i]-buyPrice);
         if(prices[i]<buyPrice){
            buyPrice=prices[i];
        }
     }
     return max;
    }
}
