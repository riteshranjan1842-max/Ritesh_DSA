package Dynamic_Programming;
import java.util.*;
public class UniquePath2 {
    public static int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
       int[][] dp = new int[m][n];
        for(int i = 0; i<m; i++) {
            for (int j = 0; j < n; j++) {
                if(grid[i][j]==1) dp[i][j]=0;
                if(i==0 || j==0) dp[i][j]=1;
                else dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }
        return dp[m-1][n-1];
        }

    }

    // Method 1 : Memoization
//    static int[][] dp;
//    public static int uniquePathsWithObstacles(int[][] grid) {
//        int m = grid.length;
//        int n = grid[0].length;
//        dp = new int[m][n];
//        for(int i = 0; i<m; i++) {
//            Arrays.fill(dp[i], -1);
//        }
//        return helper(m-1, n-1, grid);
//    }
//    public static int helper(int i, int j, int[][] grid){
//        if(i<0 || j<0) return 0;
//        if( grid[i][j]==1) return 0;
//        if(i==0 && j==0) return 1;
//
//        if(dp[i][j]!=-1) return dp[i][j];
//        return dp[i][j] = helper(i-1, j, grid) + helper(i, j-1, grid);
//    }
//}
