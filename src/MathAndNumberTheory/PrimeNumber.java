package MathAndNumberTheory;

import java.util.Scanner;

public class PrimeNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = 0;
        for(int i = 1; i<=Math.sqrt(n); i++){
            if(n%i==0){
                c+=2;
                if(i==n/i) c--;
            }
        }
        if(c==2){
            System.out.println("Prime Number");
        }
        else {
            System.out.println("Not Prime Number");
        }
    }
}
