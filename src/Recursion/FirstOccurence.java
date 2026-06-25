package Recursion;

public class FirstOccurence {
    static void main() {
        int[] nums = {4, 5, 5, 6, 6, 6, 6, 6, 8, 9};
        int target = 6;
        int temp = -1;
        int n = nums.length;
        System.out.println(firstOcc(nums,target,0,n-1));
        // Binary Search
//        int low = 0, high = n-1;
//        while (low <= high) {
//            int mid = (low + high)/2;
//
//             if (nums[mid] < target){
//                low = mid+1;
//            }
//             else if (nums[mid] > target){ high =  mid-1;}
//            else{
//                temp = mid; high = mid-1;
//            }
//        }
//        System.out.println(temp);
    }
    public static int firstOcc(int[] nums, int target, int low, int high) {
        if(low>high) return -1;
        int mid = (low+high)/2;
        if(nums[mid]>target) return firstOcc(nums,target,low,mid-1);
        else if(nums[mid]<target) return firstOcc(nums,target,mid+1,high);
        else{
           int left = firstOcc(nums,target,low,mid-1);
             return (left!=-1)? left:mid;
        }
       // return temp;
    }
}
