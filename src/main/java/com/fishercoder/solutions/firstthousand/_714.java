package com.fishercoder.solutions.firstthousand;

public class _714 {
    /**
     * The transaction fee is only charged once for each stock purchase and sale.
     * This means, you pay the fee only once for the purchase and for the sale.
     */
    public static class Solution1 {
        /**
         * Credit: Gemini
         */

        public int maxProfit(int[] prices, int fee) {
            int n = prices.length;
            //dp[i][0] means the max profit at the end of day i when NOT holding the stock
            //dp[i][1] means the max profit at the end of day i when holding the stock
            int[][] dp = new int[n][2];

            //base cases on day 0
            dp[0][0] = 0; // do nothing on day 0
            dp[0][1] = -prices[0]; // buy the stock on day 0, and we don't pay the fee at purchase time, so we'll make it consistent to pay the fee at sale time

            for (int i = 1; i < n; i++) {
                //not holding the stock at the end of day i via: either stay put without holding the stock or sold the stock held from yesterday
                dp[i][0] = Math.max(dp[i - 1][0], prices[i] + dp[i - 1][1] - fee);//you pay the fee at the sale time

                //holding the stock at the end of day i via: either stay put holding the stock from yesterday or buy the stock today using yesterday cash
                dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] - prices[i]);
            }
            return dp[n - 1][0];
        }
    }

    public static class Solution2 {
        /**
         * Credit: Gemini
         */

        public int maxProfit(int[] prices, int fee) {
            int n = prices.length;
            int[][] dp = new int[n][2];
            //dp[i][0] means the max profit at the end of day i when NOT holding the stock
            //dp[i][1] means the max profit at the end of day i when holding the stock
            dp[0][0] = 0;
            dp[0][1] = -prices[0] - fee; // we pay the fee at purchase time
            for (int i = 1; i < n; i++) {
                //not holding the stock at the end of day i via: either stay put by not holding the stock from yesterday, or sell the stock held from yesterday
                dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i]);

                //holding the stock at the end of day i via: either purchase the stock today using cash from up to yesterday, or hold the stock helo from yesterday
                dp[i][1] = Math.max(dp[i - 1][0] - fee - prices[i], dp[i - 1][1]);//so we'll continue to pay the fee at purchase time
            }
            return dp[n - 1][0];
        }
    }

    public static class Solution3 {
        /**
         * Credit: Gemini
         */
        public int maxProfit(int[] prices, int fee) {
            Integer[][] memo = new Integer[prices.length][2];
            //memo[i][0] means the max profit from day i if not holding stock
            //memo[i][1] means the max profit from day i if holding stock
            return dfs(memo, prices, fee, 0, 0);
        }

        private int dfs(Integer[][] memo, int[] prices, int fee, int i, int holding) {
            //base case: past the last day
            if (i == prices.length) {
                return 0;
            }

            //return cached result if already computed
            if (memo[i][holding] != null) {
                return memo[i][holding];
            }

            //option 1: do nothing
            int doNothing = dfs(memo, prices, fee, i + 1, holding);

            //option 2: transact: buy (if holding == 0) or sell (if holding == 1)
            Integer transact;
            if (holding == 0) {
                transact = -prices[i] + dfs(memo, prices, fee, i + 1, 1);
            } else {
                transact = prices[i] - fee + dfs(memo, prices, fee, i + 1, 0);
            }
            memo[i][holding] = Math.max(doNothing, transact);
            return memo[i][holding];
        }

    }

    public static class Solution4 {
        /*
         * O(n) time
         * O(n) space
         * credit: https://discuss.leetcode.com/topic/108009/java-c-clean-code-dp-greedy
         */
        public int maxProfit(int[] prices, int fee) {
            int n = prices.length;
            if (n < 2) {
                return 0;
            }
            int[] hold = new int[n];
            int[] sell = new int[n];
            hold[0] = -prices[0];
            for (int i = 1; i < prices.length; i++) {
                hold[i] = Math.max(hold[i - 1], sell[i - 1] - prices[i]);
                sell[i] = Math.max(sell[i - 1], hold[i - 1] - fee + prices[i]);
            }
            return sell[n - 1];
        }
    }

    public static class Solution5 {
        /*
         * O(n) time
         * O(1) space
         * credit: https://leetcode.com/articles/best-time-to-buy-and-sell-stock-with-transaction-fee/
         * <p>
         * cash: the max profit we could have if we did not have a share of stock in hand
         * hold: the max profit we could have if we hold one share of stack in hand
         * <p>
         * to transition from the i-th day to the i+1 th day, we have two options:
         * 1. sell our stock: cash = Math.max(cash, hold + prices[i] - fee)
         * 2. buy a stock: hold = Math.max(hold, cash - prices[i])
         */
        public int maxProfit(int[] prices, int fee) {
            int cash = 0;
            int hold = -prices[0];
            for (int i = 1; i < prices.length; i++) {
                cash = Math.max(cash, hold + prices[i] - fee); // this means to sell the stock: gain the current ith day's price and pay the transaction fee
                hold = Math.max(hold, cash - prices[i]); // this means to buy in this stock on the ith day's price.
            }
            return cash;
        }
    }
}
