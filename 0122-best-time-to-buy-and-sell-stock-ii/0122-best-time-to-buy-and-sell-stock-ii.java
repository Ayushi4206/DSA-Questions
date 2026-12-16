class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        for(int i=0;i<prices.length-1;i++){
            int profit=0;
            if(prices[i+1]>prices[i]){
                profit = prices[i+1]-prices[i];
            }
            maxprofit+=profit;
        }
        return maxprofit;

    }
}