package Arrays;

public class Sum {
    static void main() {
       String s = "abcd";
       s = s + " ";
       char ch = '\0';
       String t = "bcdea";
       int l1 = s.length();
       int l2 = t.length();
       for(int i = 0; i<l1; i++){
           char ch1 = s.charAt(i);
           char ch2 = t.charAt(i);
           if(ch1 != ch2){
               ch = ch2;
               break;
           }
       }
        System.out.println(ch);
    }
}