package Strings;

import java.util.Scanner;

public class AddStrings {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        System.out.println(addStrings(str1,str2));
    }
//    public static String addStrings(String nums1, String nums2) {
//        int carry = 0;
//        int i = nums1.length()-1;
//        int j = nums2.length()-1;
//        String str = "";
//        if(nums1.length()<nums2.length()) {
//            while (i >= 0) {
//                char ch1 = nums1.charAt(i);
//                char ch2 = nums2.charAt(j);
//                int sum = (ch1 - 48) + (ch2 - 48) + carry;
//                if (sum < 10) {
//                    str = sum + str;
//                    carry = 0;
//                } else {
//                    str = sum % 10 + str;
//                    carry = 1;
//                }
//                i--;
//                j--;
//            }
//            while (j >= 0) {
//                char ch = nums2.charAt(j);
//                int sum = (ch - 48) + (carry);
//                str = sum + str;
//                j--;
//            }
//        }
//        else{
//            while (j>= 0) {
//                char ch1 = nums1.charAt(i);
//                char ch2 = nums2.charAt(j);
//                int sum = (ch1 - 48) + (ch2 - 48) + carry;
//                if (sum < 10) {
//                    str = sum + str;
//                    carry = 0;
//                } else {
//                    str = sum % 10 + str;
//                    carry = 1;
//                }
//                i--;
//                j--;
//            }
//            while (i>= 0) {
//                char ch = nums1.charAt(i);
//                int sum = (ch - 48) + (carry);
//                str = sum + str;
//                i--;
//            }
//        }
//        return str;
//    }
    public static String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;

        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry != 0) {
            int n1 = (i >= 0) ? num1.charAt(i) - '0' : 0;
            int n2 = (j >= 0) ? num2.charAt(j) - '0' : 0;

            int sum = n1 + n2 + carry;

            result.append(sum % 10);
            carry = sum / 10;

            i--;
            j--;
        }

        return result.reverse().toString();
    }
}
