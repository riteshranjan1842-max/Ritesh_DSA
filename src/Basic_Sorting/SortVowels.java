package Basic_Sorting;

import java.util.ArrayList;
import java.util.Collections;

public class SortVowels {
    static void main() {
        System.out.println(sortVowels("uiAfqgiviiyggffjdjoUIAEOsuqhjkdi"));
    }
    public static String sortVowels(String s) {
        ArrayList<Character> ans = new ArrayList<>();
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='a'||ch=='e' || ch=='i' || ch=='o' || ch=='u') ans.add(ch);
            if(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') ans.add(ch);
        }
        Collections.sort(ans);
        int k = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='a'||ch=='e' || ch=='i' || ch=='o' || ch=='u') sb.append(ans.get(k++));
           else if(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') sb.append(ans.get(k++));
           else sb.append(ch);
        }
         return sb.toString();
    }
}
