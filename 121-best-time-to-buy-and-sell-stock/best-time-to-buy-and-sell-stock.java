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
    }
}