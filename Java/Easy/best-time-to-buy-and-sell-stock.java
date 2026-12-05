//https://leetcode.com/problems/best-time-to-buy-and-sell-stock
class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0, minPrice = prices[0];
        
        for (int i = 0; i < prices.length; i++){
            if (prices[i] < minPrice) minPrice = prices[i];
            maxProfit = Math.max(maxProfit, prices[i] - minPrice);
        }
        
        return maxProfit;        
    }
}
