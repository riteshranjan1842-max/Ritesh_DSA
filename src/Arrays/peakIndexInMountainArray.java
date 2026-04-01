package Arrays;

public class peakIndexInMountainArray {
    static void main() {
        int[] nums = {0,1,3,5,21,6,4};
        int n = nums.length;
        int low = 0, high = n-1;
        int max = Integer.MIN_VALUE;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid]>max){
                max = nums[mid];

                high = mid-1;
            }
            else if(nums[mid]<max){
                max = nums[mid];
                low = mid+1; ;
            }
            else{
                max = mid;
                break;
            }
        }
        System.out.println(max);
    }
}
