package Arrays;

public class DescendingBinarySearch {
    static void main() {
        int[] arr = {7,6,5,4,3,2,1};
        int mid = 5;
        int n = arr.length;
        int i = 0, j =n-1;
        while(i<=j){
            int l = (i+j)/2;
            if(mid>arr[l]){          // go right
                j = l+1;
            }
            else if(mid<arr[l]){         // go left
                i = l-1;
            }
            else{
                System.out.println("Found " + l);
                break;
            }
            System.out.println(l);
        }
    }
}
