class Solution {
    public int stockProfit(int idx,int [] arr,int buy,List<List<List<Integer>>> dp,int cap){

        if(idx == arr.length ) return 0;
        if(cap == 0) return 0;
        if(dp.get(idx).get(buy).get(cap) != -1) return dp.get(idx).get(buy).get(cap);
        int profit = 0;
        if(buy == 1){
            profit = Math.max(
            (-arr[idx] + stockProfit(idx + 1, arr, 0, dp,cap)),
            (0 + stockProfit(idx + 1, arr, 1, dp,cap)));
        }
        else{
            profit = Math.max(
            (arr[idx] + stockProfit(idx + 1, arr, 1, dp,cap-1)),
            0 + stockProfit(idx + 1, arr, 0, dp,cap));
        }
        dp.get(idx).get(buy).set(cap, profit);
        return profit;
    }
    public int maxProfit(int[] prices) {
        int n  = prices.length;
        int [][][] dp = new int[n+1][2][3];
        dp[n][1][0] =0;
        dp[n][0][0] = 0;
        for(int i  =  n-1 ; i >=0;i--){
            for(int buy = 0 ; buy <= 1;buy++){
                for(int cap = 1 ; cap <= 2;cap++){
                    if(buy == 1){
                        dp[i][buy][cap] = Math.max(
                        (-prices[i] + dp[i + 1][0][cap]),
                        (0 + dp[i + 1][1][cap]));
                    }
                    else{
                        dp[i][buy][cap] = Math.max(
                        (prices[i] + dp[i + 1][1][cap-1]),
                        (0 + dp[i + 1][0][cap]));
                    }
                }
            }
            
        }
        
        return dp[0][1][2];


    }
}