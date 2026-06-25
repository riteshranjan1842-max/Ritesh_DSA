package Recursion;

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
    static void main() {
        List<String> res = new ArrayList<String>();
        int n = 3;
        generateParenthesis(n,0,0,"",res);
        System.out.println(res);
    }
    private static void generateParenthesis(int n,int left,int right,String str,List<String> res) {
        if(right==n){
            res.add(str); return;
        }
        if(left<n){
            generateParenthesis(n,left+1,right,str+"(", res);
        }
        if(right<left){
            generateParenthesis(n,left,right+1,str+")", res);
        }

    }
}
