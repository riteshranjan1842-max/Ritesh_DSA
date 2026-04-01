package Basic_Sorting;

public class InsertionSort {
    static void main() {
        int[] arr = {4,1,7,3,9,1,0,8};
        int n = arr.length;
        print(arr);
        // Insertion sort Algorithms
        for(int i = 1; i<n; i++){
            // My method
//            for(int j = i; j>0; j--){
//                if(arr[j-1]>arr[j]){
//                    int temp = arr[j-1];
//                    arr[j-1] = arr[j];
//                    arr[j] = temp;
//                    j = i;
//                }
//            }
            // Sir Method
            int j = i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
            print(arr);
        }

    }
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
