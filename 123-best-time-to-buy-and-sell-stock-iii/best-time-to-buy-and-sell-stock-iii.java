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
        List<List<List<Integer>>> dp = new ArrayList<>(prices.length);
        int n  = prices.length;
        for(int i  =  0 ; i < n;i++){
            List<List<Integer>> buyList =  new ArrayList<>(2);
            for(int j = 0 ; j < 2;j++){
                List<Integer> capList = new ArrayList<>(3);
                for(int cap = 0 ; cap <= 2;cap++){
                    capList.add(-1);
                }
                buyList.add(capList);
            }
            dp.add(buyList);
        }
        return stockProfit(0,prices,1,dp,2);


    }
}