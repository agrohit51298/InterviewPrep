package com.rohit.prep.DSA.problems.arrays;

public class BestTimeToBuySellStock {

    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i=0; i<prices.length;i++){
            minPrice=Math.min(minPrice,prices[i]);
            if(prices[i]>minPrice){
                maxProfit=Math.max(maxProfit,(prices[i]-minPrice));
            }
        }
        return maxProfit;
    }

}
