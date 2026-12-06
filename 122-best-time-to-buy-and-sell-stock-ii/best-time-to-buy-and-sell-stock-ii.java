class Solution {
    public int maxProfit(int[] prices) {

        int buy = prices[0];
        int profit = 0;
        // int diff = 0;

        for(int i = 1 ; i < prices.length;i++){
            if(prices[i] < prices[i-1]){
                profit  +=  prices[i-1] - buy;
                buy = prices[i];
            }else if(i == prices.length -1 && buy != prices[prices.length -1]){
                profit +=  prices[i] - buy;
            }
        }
        return profit;
        
    }
}