package MultiDimensionalArray;

import java.sql.SQLOutput;

public class ForEachLoops {
    static void main() {
        int[][] arr = {{2,4,5,6,7}, {3,67,4,5,3}, {90,2,4,-2,4}};
        for(int[] a : arr){
            for(int ele : a){
                System.out.print(ele + " ");
            }
            System.out.println();
        }



//        for(int i = 0; i< arr.length; i++){
//            for(int ele : arr[i]){
//                System.out.print(ele + " ");
//            }
//            System.out.println();
//        }
    }
}
