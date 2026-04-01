package Basic_Sorting;

public class BubbleSorting {
    static void main() {
        int[] arr = {1,2,3,4,5,6,7};
        int n = arr.length;
        print(arr);
        // 1st Method Wrost case me v run karega
//        for(int i = 0; i<n; i++) { //n-1 passes
//            for (int j = 0; j < n - i - 1; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
//            print(arr);
//        }
        // 2nd method better approach
//        for(int i = 0; i<n; i++) {//n-1 passes
//            boolean isSorted = true;
//            for (int j = 0; j < n - 1; j++) {
//                if(arr[j]>arr[j+1]){
//                    isSorted = false;
//                    break;
//                }
//            }
//            if(isSorted==true) break;
//            for (int j = 0; j < n - i - 1; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//
//            }
//        }

        // 3rd method Swap count
//        for(int i = 0; i<n; i++) {
//            int swap = 0;//n-1 passes
//            for (int j = 0; j < n - i - 1; j++) {
//                if (arr[j] < arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                    swap++;
//                }
//            }
//         //   if(swap==0) break;
//            print(arr);
//        }

    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
