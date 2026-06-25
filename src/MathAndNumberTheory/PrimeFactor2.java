package MathAndNumberTheory;

import java.util.Scanner;

public class PrimeFactor2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
                while(n%2==0){
            System.out.print(2 + " ");
            n /= 2;
        }
        System.out.println();
        while(n%3==0){
            System.out.print(3 + " ");
            n /= 3;
        }
        System.out.println();
        while(n%5==0){
            System.out.print(5 + " ");
            n /= 5;
        }
        System.out.println();
        while(n%7==0){
            System.out.print(7 + " ");
            n /= 7;
        }
        System.out.println(n);
    }
}
