package Dynamic_Programming;

import java.util.Arrays;

public class MinCostClimbingStairs {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        if(n==0) return cost[0];
        int[] dp = new int[3]; // 0 to n-1
        dp[0] = cost[0];
        if(n>1) dp[1] = cost[1];
        if(n==2) return Math.min(dp[0],dp[1]);
        for(int i = 2; i < n; i++){
            dp[2] = Math.min(dp[1], dp[0]) + cost[i];
            dp[0] = dp[1];
            dp[1] = dp[2];
        }
        return Math.min(dp[1], dp[2]);
    }


//    public int minCostClimbingStairs(int[] cost) {
//        int n = cost.length;
//       int[] dp = new int[n]; // 0 to n-1
//       dp[0] = cost[0];
//       dp[1] = cost[1];
//        for(int i = 2; i < n; i++){
//            dp[i] = Math.min(dp[i-1], dp[i-2]) + cost[i];
//        }
//        return Math.min(dp[n-1], dp[n-2]);
//    }

//    static int[] dp;
//    public int minCostClimbingStairs(int[] cost) {
//        dp = new int[cost.length]; // 0 to n-1
//        Arrays.fill(dp, -1);
//        return Math.min(helper(0, cost),helper(1, cost));
//    }
//    private int helper(int i, int[] cost) {
//        if(i>=cost.length) return 0;
//        if(dp[i]!=-1) return dp[i];
//        return dp[i] = cost[i] + Math.min(helper(i+1, cost),helper(i+2, cost));
//    }
}
