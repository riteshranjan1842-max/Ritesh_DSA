package MultiDimensionalArray;

public class MaxElementOf2DArray {
    static void main() {
        int[][] arr = {{2,4,5,6,7}, {3,67,4,5,3}, {90,2,4,-2,4}};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i = 0; i< arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
                if (arr[i][j] < min) {
                    min = arr[i][j];
                }
            }
        }
        System.out.println(max);
            System.out.println(min);
    }
}
