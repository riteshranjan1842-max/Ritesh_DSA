package Arrays;

public class FirstAndLastOccurence {
    static void main() {
        int[] nums = {5,7,7,8,8,8,8,8,10};
        int target = 5;
        int[] result =new int[2];
        int low = 0, high = nums.length-1;
        int i = -1, j = -1;;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid]>target) high = mid-1;
            else if(nums[mid]<target) low = mid+1;
            else{
                i = mid;
                high = mid-1;
            }
        }
        low = 0;
        high = nums.length-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid]>target) high = mid-1;
            else if(nums[mid]<target) low = mid+1;
            else{
                j = mid;
                low = mid +1;
            }
        }
        result[0] = i;
        result[1] = j;
        print(result);
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
