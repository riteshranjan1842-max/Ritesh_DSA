package Dynamic_Programming;
import java.util.*;
public class UniquePaths {
    // Space optimization
    public static int uniquePaths(int m, int n) {
        int[][] dp = new int[2][n];
        for(int j = 0; j<n; j++){ // filling zeroth row with 1
            dp[0][j] = 1;
        }
        dp[1][0] = 1;
        for(int i = 1; i<=m-1; i++){
            // filling 1st row
            if(i%2 != 0)
            for(int j = 0; j<n; j++){
                dp[1][j] = dp[1][j-1] + dp[0][j];
            }
            else
            for(int j = 0; j<n; j++){
                dp[0][j] = dp[0][j-1] + dp[1][j];
            }
            // copyting 1st row to zeroth row
//            for(int j = 0; j<n; j++){
//                dp[0][j] = dp[1][j];
//            }
            dp[1][0] = 1;
        }
        return dp[1][n-1];
    }


//    public static int uniquePaths(int m, int n) {
//       int[][] dp = new int[m][n];
//       for(int i = 1; i<m; i++){
//           for(int j = 1; j<n; j++){
//               if(i==1 || j==1) dp[i][j] = 1;
//               else dp[i][j] = dp[i-1][j] + dp[i][j-1];
//           }
//       }
//       return dp[m-1][n-1];
//    }


    // Memorization Method
//    static int[][] dp;
//    public static int uniquePaths(int m, int n) {
//        dp = new int[m+1][n+1];
//       return helper(m, n);
//    }
//    public static int helper(int m, int n) {
//        if(m == 1 || n == 1) return 1;
//        if(dp[m][n] != 0) return dp[m][n];
//        return dp[m][n] = uniquePaths(m-1, n) + uniquePaths(m, n-1);
//    }
}
