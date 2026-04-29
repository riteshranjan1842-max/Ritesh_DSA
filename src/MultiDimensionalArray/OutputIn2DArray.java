package MultiDimensionalArray;

import java.util.Scanner;

public class OutputIn2DArray {
    static void main() {
        Scanner sc = new Scanner(System.in);
       int[][] arr = new int[3][4];
       // int[][] arr = {{2,4,5,6,7}, {3,67,4,5,3}, {90,2,4,2,4}};
       // System.out.println(arr.length + " " + arr[0].length); // rows and columns
        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j<arr[0].length; j++){
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j<arr[0].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
