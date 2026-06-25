package Recursion;

public class GCDof2Number {
    static void main() {
        System.out.println(Gcd(200,150000));
    }
    public static int Gcd(int a, int b) {
       return helper(Math.min(a,b),Math.max(a,b));
    }
    // helper function
    public static int helper(int a, int b) {
        if(b%a==0) return a;
        return Gcd(b%a,a);
    }

    // TLE error
//    public static int Gcd(int a, int b) {
//        int hcf = 1;
//         for(int i = 2; i<=Math.min(a,b); i++){
//             if(a%i==0 && b%i==0) hcf = i;
//         }
//         return hcf;
//    }

}
