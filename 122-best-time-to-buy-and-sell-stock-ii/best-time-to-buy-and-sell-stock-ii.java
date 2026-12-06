class Solution {

    public int stockProfit(int idx,int [] arr,int buy,List<List<Integer>> dp){

        if(idx == arr.length ) return 0;
        if(dp.get(idx).get(buy) != -1) return dp.get(idx).get(buy);
        int profit = 0;
        if(buy == 1){
            profit = Math.max(
            (-arr[idx] + stockProfit(idx + 1, arr, 0, dp)),
            (0 + stockProfit(idx + 1, arr, 1, dp))
        );
        }
        else{
            profit = Math.max(
            (arr[idx] + stockProfit(idx + 1, arr, 1, dp)),
            0 + stockProfit(idx + 1, arr, 0, dp)
        );
        }
        dp.get(idx).set(buy, profit);
        return profit;
    }
    public int maxProfit(int[] prices) {
        int n = prices.length ;
        List<List<Integer>> dp = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            List<Integer> row = new ArrayList<>(2);
            row.add(-1);
            row.add(-1);
            dp.add(row);
        }
        return stockProfit(0,prices,1,dp);

        // int buy = prices[0];
        // int profit = 0;
        // // int diff = 0;

        // for(int i = 1 ; i < prices.length;i++){
        //     if(prices[i] < prices[i-1]){
        //         profit  +=  prices[i-1] - buy;
        //         buy = prices[i];
        //     }else if(i == prices.length -1 && buy != prices[prices.length -1]){
        //         profit +=  prices[i] - buy;
        //     }
        // }
        // return profit;
        
    }
}