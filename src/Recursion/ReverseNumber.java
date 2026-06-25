package Recursion;

public class ReverseNumber {
    static void main() {
        System.out.println(reverse(100,0));
    }
    public static int reverse(int n, int r){
        if(n==0) return r;
        return reverse(n/10, r*10+n%10);
    }
}
