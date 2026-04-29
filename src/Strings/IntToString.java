package Strings;

import java.util.Scanner;

public class IntToString {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        String s = "";
//        s += n;
        String s = Integer.toString(n);
        System.out.println(s);
    }
}
