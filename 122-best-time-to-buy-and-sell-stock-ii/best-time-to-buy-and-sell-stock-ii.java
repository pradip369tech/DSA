class Solution {

    // public int stockProfit(int idx,int [] arr,int buy,List<List<Integer>> dp){

    //     if(idx == arr.length ) return 0;
    //     if(dp.get(idx).get(buy) != -1) return dp.get(idx).get(buy);
    //     int profit = 0;
    //     if(buy == 1){
    //         profit = Math.max(
    //         (-arr[idx] + stockProfit(idx + 1, arr, 0, dp)),
    //         (0 + stockProfit(idx + 1, arr, 1, dp))
    //     );
    //     }
    //     else{
    //         profit = Math.max(
    //         (arr[idx] + stockProfit(idx + 1, arr, 1, dp)),
    //         0 + stockProfit(idx + 1, arr, 0, dp)
    //     );
    //     }
    //     dp.get(idx).set(buy, profit);
    //     return profit;
    // }
    public int maxProfit(int[] prices) {
        int n = prices.length ;
        int [][] dp = new int[n][2];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        dp[n-1][0] =prices[n-1];
        dp[n-1][1] = 0;
        for(int i = n-2 ; i >=0;i--){
            for(int buy = 0 ; buy < 2 ; buy++){
                int profit = 0;
                if(buy == 1){
                    profit = Math.max(
                    -prices[i] + dp[i + 1][0] ,
                    dp[i + 1][1]);
                }
                else{
                    profit = Math.max(
                    prices[i] + dp[i + 1][1] ,
                    dp[i + 1][0]);
                }
                dp[i][buy] = profit;  
            }
        }
        return dp[0][1];

        
    }
}