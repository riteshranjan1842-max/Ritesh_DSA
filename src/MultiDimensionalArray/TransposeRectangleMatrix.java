package MultiDimensionalArray;

import static MultiDimensionalArray.RowAndColumnReverse.print2;

public class TransposeRectangleMatrix {
    static void main() {
        int[][] arr = {{1,2,3},{4,5,6}};
        print2(arr);
        int m =  arr.length;
        int n = arr[0].length;
        int[][] transpose = new int[n][m];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                transpose[i][j] = arr[j][i];
            }
        }
        System.out.println();
        System.out.println("Transpose Matrix");
        print2(transpose);
    }
}
