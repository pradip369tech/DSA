class Solution {
    // public int stockProfit(int idx,int [] arr,int buy,List<List<List<Integer>>> dp,int cap){

    //     if(idx == arr.length ) return 0;
    //     if(cap == 0) return 0;
    //     if(dp.get(idx).get(buy).get(cap) != -1) return dp.get(idx).get(buy).get(cap);
    //     int profit = 0;
    //     if(buy == 1){
    //         profit = Math.max(
    //         (-arr[idx] + stockProfit(idx + 1, arr, 0, dp,cap)),
    //         (0 + stockProfit(idx + 1, arr, 1, dp,cap)));
    //     }
    //     else{
    //         profit = Math.max(
    //         (arr[idx] + stockProfit(idx + 1, arr, 1, dp,cap-1)),
    //         0 + stockProfit(idx + 1, arr, 0, dp,cap));
    //     }
    //     dp.get(idx).get(buy).set(cap, profit);
    //     return profit;
    // }
    public int maxProfit(int[] prices) {
        int n  = prices.length;
        int [][][] dp = new int[n+1][2][3];
        dp[n][1][0] =0;
        dp[n][0][0] = 0;
        for(int i  =  n-1 ; i >=0;i--){
                
                    
                        dp[i][1][1] = Math.max(
                        (-prices[i] + dp[i + 1][0][1]),
                        (0 + dp[i + 1][1][1]));
                        dp[i][1][2] = Math.max(
                        (-prices[i] + dp[i + 1][0][2]),
                        (0 + dp[i + 1][1][2]));
                    
                    
                        dp[i][0][1] = Math.max(
                        (prices[i] + dp[i + 1][1][0]),
                        (0 + dp[i + 1][0][1]));
                        dp[i][0][2] = Math.max(
                        (prices[i] + dp[i + 1][1][1]),
                        (0 + dp[i + 1][0][2]));
                    
                
            
            
        }
        
        return dp[0][1][2];


    }
}