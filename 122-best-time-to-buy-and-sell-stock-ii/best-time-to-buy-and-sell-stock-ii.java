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
        // int [][] dp = new int[n][2];
        // for (int[] row : dp) {
        //     Arrays.fill(row, -1);
        // }
        // B =prices[n-1];
        // NB = 0;
        int  curBuy,curNotBuy,aheadNotBuy=prices[n-1],aheadBuy = 0;
        for(int i = n-2 ; i >=0;i--){
            curBuy = Math.max(
                    -prices[i] + aheadNotBuy ,
                    aheadBuy );
            curNotBuy =Math.max(
                    prices[i] + aheadBuy ,
                    aheadNotBuy);
            aheadBuy = curBuy;
            aheadNotBuy = curNotBuy  ;
        }
        return aheadBuy;

        
    }
}