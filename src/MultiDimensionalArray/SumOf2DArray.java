package MultiDimensionalArray;

public class SumOf2DArray {
    static void main() {
        int[][] arr = {{2,4,5,6,7}, {3,67,4,5,3}, {90,2,4,2,4}};
        int sum = 0;
        for(int i = 0; i< arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println(sum);
    }
}
