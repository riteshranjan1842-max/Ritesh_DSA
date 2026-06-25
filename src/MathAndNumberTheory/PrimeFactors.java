package MathAndNumberTheory;

import java.util.Scanner;

public class PrimeFactors {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 2; i<=Math.sqrt(n); i++) {
            if(n%i==0) {
                if(isPrime(i)) System.out.print(i + " ");
            }
        }
    }
    public static boolean isPrime(int n) {
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) { return false; }
        }
        return true;
    }
}
