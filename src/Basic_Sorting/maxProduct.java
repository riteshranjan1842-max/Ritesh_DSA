package Basic_Sorting;

import java.util.ArrayList;
import java.util.Collections;

public class maxProduct {
    static void main() {
        int n = 124;
        ArrayList<Integer> arr = new ArrayList<>();
        while(n>0){
            int temp = n%10;
            arr.add(temp);
            n /= 10;
        }
        Collections.sort(arr);
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
        int m = arr.size();
        int p = arr.get(m-1) * arr.get(m-2);
        System.out.println(p);
    }

}
