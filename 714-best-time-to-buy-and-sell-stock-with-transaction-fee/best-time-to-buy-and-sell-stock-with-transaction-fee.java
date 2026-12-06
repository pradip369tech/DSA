class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length ;
        
        int  curBuy,curNotBuy,aheadNotBuy=prices[n-1],aheadBuy = 0;
        for(int i = n-2 ; i >=0;i--){
            curBuy = Math.max(
                    -prices[i] + aheadNotBuy -fee ,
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