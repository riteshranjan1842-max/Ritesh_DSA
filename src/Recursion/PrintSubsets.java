package Recursion;

import java.util.ArrayList;

public class PrintSubsets {
    static void main() {
        String s =  "abc";
        ArrayList<String> list = new ArrayList<>();
        subsets("",s,0,list);
        System.out.println(list);
    }
    public static void  subsets(String ans, String s, int idx, ArrayList<String> list) {
        if(idx==s.length()) {
           list.add(ans);
            return ;
        }
        char ch = s.charAt(idx);
        subsets(ans+ch,s,idx+1,list); // pick
        subsets(ans,s,idx+1,list); // skip
    }
}
