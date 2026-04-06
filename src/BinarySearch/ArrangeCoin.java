package BinarySearch;
// leetcode 441
public class ArrangeCoin {
    static void main() {
        int n = 555;
        // 1st Method without binary search
//        int k = (int)(Math.sqrt(8*n + 1) - 1)/2;
//        System.out.println(k);
        System.out.println(arrangeCoins(n));
    }
    // 2nd method O(logn)
    public static int arrangeCoins(long n) {
        return (int)(Math.sqrt(8*n+1)-1)/2;
    }
    public static long mySqrt(long x) {
        if(x==0) return 0;
        long low = 1, high = x;
        long sqrt = 1;
        while(low<=high){
            long mid = (low+high)/2;
            if(mid<=x/mid){
                low = mid+1;
                sqrt = mid;
            }
            else high = mid-1;
        }
        return sqrt;
    }
}
