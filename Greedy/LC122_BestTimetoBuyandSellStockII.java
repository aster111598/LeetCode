package Greedy;

public class LC122_BestTimetoBuyandSellStockII {
    public static void main(String args[]) {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        Solution122 sol = new Solution122();
        System.out.println(sol.maxProfit(prices));
    }
}

class Solution122 {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        int totalProfit = 0;
        int tempProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            tempProfit = prices[i] - prices[i - 1];
            if (tempProfit > 0) {
                totalProfit = totalProfit + tempProfit;
            }
        }
        return totalProfit;
    }
}
