package MultiDimensionalArray;

public class PrintColumnWise {
    static void main(String[] args) {
        int[][] arr = {{2,4,5,6,7}, {3,67,4,5,8,3}, {90,2,4,-2,7}};
        for(int i = 0; i<arr[0].length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }
}
