package Recursion;

import java.util.Scanner;

public class DecreasingIncreasing {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        DecInc(5);
    }
    public static void DecInc(int n) {
        if(n==0) return;
       // DecInc(n-1);
        System.out.print(n + " ");
        DecInc(n-1);
        if(n!=1)
        System.out.print(n+" ");
    }
}
