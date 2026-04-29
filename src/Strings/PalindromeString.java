package Strings;

import java.util.Scanner;

public class PalindromeString {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String s = sc.nextLine();
        int i = 0, j = s.length() - 1;
        boolean check = true;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)){
                check = false;
                break;
            }
            i++;
            j--;
        }
        if (check){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
}
