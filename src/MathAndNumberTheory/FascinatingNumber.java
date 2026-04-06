package MathAndNumberTheory;

public class FascinatingNumber {
    static void main() {
           if(isFascinating(267))
               System.out.println("Fascinating");
           else
               System.out.println("Not Fascinating");
    }
    public static boolean isFascinating(int n) {
        if(2*n>=1000 || 3*n>=1000) return false;
        if(Count(n,0)>=1) return false;
        int rev = 0;
        for(int i = 1; i<=9; i++){
            if(Count(n,i)>1) return false;
        }
         rev = Concatenating(n,2*n);
        rev = Concatenating(rev,3*n);
        if(Count(rev,0)>=1) return false;
        for(int i = 1; i<=9; i++){
            int s = Count(rev,i);
            if(s>1) return false;
        }
        print(rev);
        return true;
    }
    public static int Concatenating(int s1,int s2){
        int rev = 0;
        while(s1!=0){
            rev = rev*10 + s1%10;
            s1 /= 10;
        }
        rev = Reverse(rev);
        print(rev);
        while(s2!=0) {
            rev = rev * 10 + s2 % 10;
            s2 /= 10;
        }
        rev = Reverse(rev);
     //  print(rev);
        return rev;
    }
    public static int Reverse(int n){
        int r = 0;
        while(n!=0){
            r = r*10 + n%10;
            n /= 10;
        }
        return r;
    }
    public static int Count(int n, int k){
        int c = 0;
        while(n!=0){
            int temp = n%10;
            if(temp==k) c++;
            n /= 10;
        }
        return c;
    }
    public static void print(int n){
        System.out.println(n);
    }
}
