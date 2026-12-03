class Solution {
    public int countSquares(int[][] matrix) {
        int count = 0;
        int [][]dp = new int[matrix.length][matrix[0].length];
        for(int i = 0 ; i <  matrix[0].length;i++){
            dp[0][i] = matrix[0][i];
        }
        for(int i = 0 ; i <  matrix.length;i++){
            dp[i][0] = matrix[i][0];
        }
        
        for(int i  = 1; i < matrix.length;i++ ){
            for(int j =1; j < matrix[0].length;j++){
                if(matrix[i][j]== 1){
                dp[i][j] = Math.min(dp[i-1][j],Math.min(dp[i-1][j-1],dp[i][j-1])) + 1;
                }
                else{
                    dp[i][j] = 0;
                }
            }
        }
        for(int i  = 0; i < matrix.length;i++ ){
            for(int j =0; j < matrix[0].length;j++){
                System.out.print( dp[i][j]);
                count += dp[i][j];
            }
            System.out.println();
        }
        
        
        return count;
    }   

}