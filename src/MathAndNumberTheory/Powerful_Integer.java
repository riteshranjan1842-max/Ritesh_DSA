package MathAndNumberTheory;

import java.util.List;
import java.util.ArrayList;
public class Powerful_Integer {
    static void main() {
        System.out.println(powerfulIntegers(81,  21,900000));
    }
    public static List<Integer> powerfulIntegers(int x, int y, int bound) {
        List<Integer> ans = new ArrayList<>();
        int sum = 0;
        for(int i = 0; i<=bound; i++){
            for(int j = 0; j<=bound; j++){
                sum = (int)(Math.pow(x,j) + Math.pow(y,i));
                if(sum<=bound && !(ans.contains(sum))) ans.add(sum);
            }
        }
        return ans;
    }
}
