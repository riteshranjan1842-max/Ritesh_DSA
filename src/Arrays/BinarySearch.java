package Arrays;

public class BinarySearch {
    static void main() {
        int[] arr = {1,2,3,4,5,7,9};
        int mid = 6;
        int n = arr.length;
        int i = 0, j =n-1;
        while(i<=j){
            int l = (i+j)/2;
            if(mid>arr[l]){          // go right
                i = l+1;
            }
         else if(mid<arr[l]){         // go left
                j = l-1;
            }
          else{
              System.out.println("Found");
              break;
          }
        }
    }
}
