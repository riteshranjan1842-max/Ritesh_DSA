package Basic_Sorting;

public class Move0toEnd {
    static void main() {
        int[] arr = {3,5,0,0,4};
        int n = arr.length;
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
// My method
//        for(int k = 1; k<=n; k++) {
//            for (int i = 0; i < n - 1; i++) {
//                if (arr[i] == 0) {
//                    int j = i;
//                    while (j < n - 1) {
//                        arr[j] = arr[j + 1]; // this logic is time comsuming O(n3)
//                        j++;
//                    }
//                    arr[n - 1] = 0;
//                }
//            }
//        }
        // Sir Method
       int j = 0;
       for(int i = 0; i<n; i++){
           if(arr[i]!=0){
               if(i!=j){
                   int temp = arr[i];
                   arr[i] = arr[j];
                   arr[j] = temp;
               }
               j++;
           }

       }
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
