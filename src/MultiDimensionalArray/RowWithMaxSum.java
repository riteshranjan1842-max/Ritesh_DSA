package MultiDimensionalArray;

public class RowWithMaxSum { // columns wala v done
    static void main() {
        int[][] arr = {{2,4,5,6,7}, {3,67,4,5,3}, {90,2,4,-22,4}};
        int maxSum = 0;
        int row = -1;
        for(int i = 0; i<arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[0].length; j++) {
                sum += arr[i][j];
            }
            if(sum>maxSum) { row = i;
            maxSum = sum;}
        }
        System.out.println(maxSum + " " + row);

        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j<arr[0].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

