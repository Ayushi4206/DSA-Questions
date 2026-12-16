class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
        for(int i=0;i<prices.length-1;i++){
            int profit=0;
            int bp = prices[i];
            int sp= prices[i+1];
            if(sp>bp){
                profit = sp-bp;
            }
            maxprofit+=profit;
        }
        return maxprofit;

    }
}