package BinarySearch;

public class SingleAmongDoubles {
    static void main() {
        int[] arr = {1,2,2,3};
        int n = arr.length;
        if(arr[0]!=arr[1]){ System.out.println(arr[0]); }
        if(arr[n-1]!=arr[n-2]){ System.out.println(arr[n-1]);}
        int low = 0;
        int c = 0;
        int high = arr.length-2;
       while(low<=high){
           int mid = (low+high)/2;
           if(arr[mid]==arr[mid+1]){
               if((mid+1)%2==1) low = mid+1;
               else high = mid-1;
           }
           else if(arr[mid]==arr[mid-1]){
               if((mid-1)%2==1) high = mid-1;
               else low = mid+1;
           }
           else {
               c = mid;
               break;
           }
       }
        System.out.println(arr[c]);
    }
}
