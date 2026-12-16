class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;
        int lowest = prices[0];
        for(int i = 0; i < prices.length ; i ++){
            // lowest to buy, biggest to sell
            // get the lowest until today
            lowest = Math.min(lowest, prices[i]);
            // get the profit if we sell today
            res = Math.max(res, prices[i] - lowest);
        }
        return res;
    }
}