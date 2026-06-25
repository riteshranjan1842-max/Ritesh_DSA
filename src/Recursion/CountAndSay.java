package Recursion;

public class CountAndSay {
    static void main() {
        System.out.println(count(4));
    }
    public static String count(int n){
        if(n==1) return "1";
        String s = count(n-1);
        int i = 0, j = 0;
        String ans = "";
        while(j < s.length()){
              if(s.charAt(i)== s.charAt(j)) j++;
              else{
                  int feq = j-i;
                  ans +=  feq;
                  ans +=  s.charAt(i);
                  i = j;
              }
        }
        int feq = j-i;
        ans +=  feq;
        ans +=  s.charAt(i);
        return ans;
    }
}
