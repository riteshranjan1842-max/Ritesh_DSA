package BinarySearch;

public class SearchInSortedAndRotatedArray {
    public static int search(int[] arr, int target) {
        int n = arr.length;
       // int idx = -1;
        int low = 0, high = n-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==target) return mid;
           else if(arr[low]<=arr[mid]){ // low to mid is sorted
                if(arr[low]<=target && target<arr[mid]) high = mid-1;
                else low = mid +1;
            }
            else{ // mid to right is sorted
                if(target>arr[mid] && target<=arr[high]) low = mid +1;
                else high = mid-1;
            }
        }
        return -1;
    }
    static void main() {
        int[] arr = {5,6,7,8,9,10,11,1,2,3};
        int target =11;
        System.out.println(search(arr, target));
    }
}
