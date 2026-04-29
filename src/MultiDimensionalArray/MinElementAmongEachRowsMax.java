package MultiDimensionalArray;

public class MinElementAmongEachRowsMax {
    static void main() {
        int[][] arr = {{2,4,5,6,7}, {3,67,4,5,3}, {90,2,4,-2,4}};
        int min = Integer.MAX_VALUE;
        for(int i = 0; i< arr.length; i++) {
            int max = Integer.MIN_VALUE;
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
            min = Math.min(max, min);
        }
        System.out.println(min);
    }
}
