package com.jitendrabuzz.corejava.arrays;

public class BestTimeToBuySellStocks {
    private int buyPrice = Integer.MAX_VALUE;
    private int maxProfit = 0;

    private int buyAndSellStock(int price[]) {
        for (int i = 0; i < price.length; i++) {
            if (buyPrice < price[i]) {
                int todayProfit = price[i] - buyPrice;
                maxProfit = Math.max(todayProfit, maxProfit);
            } else {
                buyPrice = price[i];
            }
        }
        return maxProfit;
    }

    public int buySellStocks(int price[]) {
        return buyAndSellStock(price);
    }
}
