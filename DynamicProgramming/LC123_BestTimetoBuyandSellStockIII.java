package DynamicProgramming;

public class LC123_BestTimetoBuyandSellStockIII {
    public static void main(String args[]) {
        int prices[] = { 7, 6, 4, 3, 1 };
        solution123 sol = new solution123();

        System.out.println(sol.maxProfit(prices));
    }
}

class solution123 {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2)
            return 0;

        int buy1 = Integer.MIN_VALUE;
        int sell1 = 0;
        int buy2 = Integer.MIN_VALUE;
        int sell2 = 0;

        for (int p : prices) {
            buy1 = Math.max(buy1, -p); // 第一次買：用當前價建倉或保持
            sell1 = Math.max(sell1, buy1 + p); // 第一次賣：賣掉或保持
            buy2 = Math.max(buy2, sell1 - p); // 第二次買：用第一次賣的利潤再買或保持
            sell2 = Math.max(sell2, buy2 + p); // 第二次賣：賣掉或保持
        }
        return sell2;
    }
}
