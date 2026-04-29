package Strings;

import java.util.Arrays;

public class StringCompressed {
    static void main() {
        char[] arr = {'a','a','b', 'b',  'c','c','c'};
        int len = compress(arr);
        System.out.println(len);
    }
    public static int compress(char[] chars) {
        int i = 0, j = 0;
        String s = "";
        Arrays.sort(chars);
        while(j<chars.length){
            if(chars[i]==chars[j]) j++;
            else{
                if(j-i==1) s += chars[i];
                else{
                    s += chars[i];
                    s += j-i;
                }
                i=j;
            }
        }
        if(j-i==1) s += chars[i];
        else{
            s += chars[i];
            s += j-i;
        }


        char[] ch = s.toCharArray();
        print(ch);
        return ch.length;
    }
    public static void print(char[] arr){
        for(char ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
