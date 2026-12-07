class Solution {
    public int maxProfit(int[] prices) {
        int currentProfit = 0;
        int previousPrice = prices[0];

        for (int i = 1; i < prices.length; i++) {
            if (previousPrice < prices[i])
                currentProfit += prices[i] - previousPrice;
            previousPrice = prices[i];
        }

        return currentProfit;
    }
}