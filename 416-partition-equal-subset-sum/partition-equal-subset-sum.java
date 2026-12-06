class Solution {
    public  boolean checkArray(int idx , int []arr,int total,int sum,Boolean [][]dp){
        if(sum == (total - sum)){
            return true;
        }
        if(idx == arr.length) return false;
        if(dp[idx][sum] != null) return dp[idx][sum];
        
        boolean first = checkArray(idx + 1,arr,total,sum + arr[idx],dp);
        boolean second =checkArray(idx + 1,arr,total,sum,dp);
        dp [idx][sum] = first || second;
        return (first || second);

    }
    public boolean canPartition(int[] nums) {
        int total =0;
        for(int i : nums){
            total += i;
        }
        Boolean [][]dp = new Boolean [nums.length][total];
        
        return checkArray(0,nums,total,0,dp);
        

    }
}