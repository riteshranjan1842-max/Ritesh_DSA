package Arrays;

public class RotateArray {
    static void main() {
        int[] arr = {1,2,3,4,5,6,7};
        int n = arr.length;
        int k = 100;
        while(k>n) {
            k -= n;
        }
        Reverse(arr,0,n-1);
        print(arr);
        Reverse(arr, 0, k-1);
        print(arr);
        Reverse(arr, k, n-1);
        print(arr);

    }
  public  static int[] Reverse(int[] arr, int i, int j){
        int n = arr.length;

        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++; j--;
        }
        return arr;
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
