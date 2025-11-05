package Greedy;

public class LC121_BestTimetoBuyandSellStock {
    public static void main(String args[]) {
        int[] prices = { 7, 8, 3, 5, 1, 4 };
        Solution121 sol = new Solution121();
        System.out.println(sol.maxProfit(prices));
    }
}

class Solution121 {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
            if ((prices[i] - minPrice) > maxProfit) {
                maxProfit = prices[i] - minPrice;
            }
        }
        return maxProfit;
    }
}
