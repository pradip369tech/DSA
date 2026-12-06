class Solution {
    public int maxProfit(int[] prices) {
        int small,large,diff;
        if(prices.length <=1) return 0;
        small = prices[prices.length -1];
        large = prices[prices.length -1];
        diff = 0;
        for(int i = prices.length -2 ; i >=0; i--){
            if(prices[i] < small){
                small = prices[i];
                if(diff <large - small) diff=large - small;
            }
            else if(prices[i] > large){
                small = prices[i];
                large = prices[i];
            }

        }
        return diff;
        // int small = prices[0], profit = 0;
        // if(prices.length <=1) return 0;
        
        // for(int i = 1 ; i  < prices.length ; i++){
        //     int cost = prices[i] - small;
        //     profit = Math.max(cost,profit);
        //     small = Math.min(prices[i],small);

        // }
        // return profit;
    }
}