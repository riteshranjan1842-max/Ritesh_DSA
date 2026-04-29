package MultiDimensionalArray;

public class RowAndColumnReverse {
    static void main() {
        // 1st reverse the rows then columns
        int[][] arr = {{2,4,5,6,3}, {3,67,4,5,5}, {90,2,4,6,-2}, {23,5,7,6,3}};
//        print2(arr);
     //   System.out.println();
        for(int i = 0; i< arr.length; i++){
                Reverse(arr[i]);
             //   print(arr[i]);
        }
   //    System.out.println();
//        print2(arr);
//        System.out.println();
        int j = arr.length-1;
        for(int i = 0; i< arr.length; i++){
            int k = 0;
            while(i<j && k<arr[i].length){
                int temp = arr[i][k];
                arr[i][k] = arr[j][k];
                arr[j][k] = temp;
                k++;
            }
            j--;
        }
        System.out.println();
        print2(arr);
    }
    public static int[] Reverse(int[] arr) {
        int i = 0;
        int j = arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return arr;
    }
    public static void print(int[] arr){
        for(int i = 0; i< arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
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
