package Dynamic_Programming;

public class NthFibonacciNumber {
   // static int[] dp;
    static void main() {
       // dp = new int[45];
        //System.out.println(findNthFib(44));
        System.out.println(fibo(44));
    }
//    public static int  findNthFib(int n) {
//        if(n<=1) return n;
//        if(dp[n] != 0) return dp[n];
//        int ans = findNthFib(n-1) + findNthFib(n-2);
//        dp[n] = ans;
//        return ans;
//    }
    public static int fibo(int n){
        if(n<=1) return n;
        return fibo(n-1)+fibo(n-2);
    }
}
