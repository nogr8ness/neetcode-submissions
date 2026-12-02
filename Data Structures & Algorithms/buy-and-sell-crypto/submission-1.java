class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int maxProfit = 0;

        int left = 0;
        int right = 1;

        while(right < prices.length) {
            //Check if transaction is profitable
            if(prices[right] > prices[left]) {
                profit = prices[right] - prices[left];
                maxProfit = Math.max(profit, maxProfit);
            }
            else
                left = right;
            right++;
        }

        return maxProfit;
    }
}
