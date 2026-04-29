package MultiDimensionalArray;

public class SnakePaternPrint {
    static void main() {
        int[][] arr = {{2,4,5,6,3}, {3,67,4,5,5}, {90,2,4,6,-2}, {23,5,7,6,3}};
        //Column wise
        print(arr);
        System.out.println();
        for(int i = 0; i< arr[0].length; i++){
            if(i%2==0) {
                for (int j = 0; j < arr.length; j++) {
                    System.out.print(arr[j][i] + " ");
                }
            }
            else{
                for (int j = arr.length-1; j>=0; j--) {
                    System.out.print(arr[j][i] + " ");
                }
            }
         //   System.out.println();
        }

        // ROW wise
//        print(arr);
//        System.out.println();
//        for(int i = 0; i< arr.length; i++){
//            if(i%2==0) {
//                for (int j = 0; j < arr[i].length; j++) {
//                    System.out.print(arr[i][j] + " ");
//                }
//            }
//            else{
//                for (int j = arr[i].length-1; j>=0; j--) {
//                        System.out.print(arr[i][j] + " ");
//                    }
//            }
//            System.out.println();
//        }

    }
    public static void print(int[][] arr){
        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j< arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
           System.out.println();
        }
    }
}
