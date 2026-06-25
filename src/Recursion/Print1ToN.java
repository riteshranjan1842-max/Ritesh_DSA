package Recursion;

import java.util.Scanner;

public class Print1ToN {
    static int n;
    static void main() {
       Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
       // print1ToN(1,n);
        print1ToN(n);
    }

    public static void print1ToN(int n) {
        if(n==0) return;
        print1ToN(n-1);
        System.out.print(n+" ");
    }

//    public static void print1ToN(int k) {
//        if(k>n) return;
//         System.out.print(k+" ");
//         print1ToN(k+1);
//    }


//    public static void print1ToN(int k,int n) {
//        if(k>n) return;
//        System.out.print(k+" ");
//        print1ToN(k+1,n);
//    }
}
