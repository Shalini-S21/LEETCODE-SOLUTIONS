
class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n+1][amount+1];

        for(int j=1;j<=amount;j++)
            dp[0][j] = amount+1;

        for(int i=1;i<=n;i++) {
            for(int j=1;j<=amount;j++) {

                if(j < coins[i-1]) {
                    dp[i][j] = dp[i-1][j];
                }
                else {
                    int inc = 1 + dp[i][j-coins[i-1]];
                    int exc = dp[i-1][j];

                    dp[i][j] = Math.min(inc,exc);
                }
            }
        }

        return dp[n][amount] > amount ? -1 : dp[n][amount];
    }
}
