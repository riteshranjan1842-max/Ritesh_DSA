package Dynamic_Programming;

public class FriendPairingProblem {
    public int countFriendsPairings(int n) {
        int[] dp = new int[n+1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i-1] + (i-1)*dp[i-2];
        }
        return dp[n];
    }

//    public int countFriendsPairings(int n) {
//        int[] dp = new int[n+1];
//        return friends(n, dp);
//    }
//    public int friends(int n,  int[] dp) {
//        if(n<=2) return n;
//        if(dp[n]!=0) return dp[n];
//        int frnd = friends(n-1, dp) + (n-1)*friends(n-2, dp);
//        return dp[n] = frnd;
//
//    }
}
