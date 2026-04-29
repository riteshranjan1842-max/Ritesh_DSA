package MultiDimensionalArray;

public class TransposeSquareMatrix {
    static void main() {
        int[][] arr = {{2,4,5,6}, {3,6,4,5}, {9,2,4,2}, {5,9,8,7}};
        System.out.println("Matrix");
        print2(arr);
        System.out.println();
       for(int i = 0; i< arr.length; i++){
           for(int j = 0; j<i; j++){
               int temp = arr[i][j];
               arr[i][j] = arr[j][i];
               arr[j][i] = temp;
           }
       }
        System.out.println("Transpose Square Matrix");
        print2(arr);
    }
    public static void print2(int[][] arr){
        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j< arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
