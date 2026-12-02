class Solution {
    public int maxProfit(int[] prices) {
       int minday = prices[0];
       int profit = 0;
       int maxprofit = 0;
       for(int i = 0; i < prices.length; i++){
        if(prices[i]<minday){
            minday = prices[i];
        }else{
            profit = prices[i] - minday;
            maxprofit = Math.max(maxprofit,profit);
        }
       } 

       return maxprofit;
    }
}