package Arrays;
import java.util.Arrays;

public class TwoSneakyNumber {
    static void main() {
          int[] nums = {0,3,2,1,3,2};
        System.out.println(getSneakyNumbers(nums));

    }
    public static int[] getSneakyNumbers(int[] nums) {
        Arrays.sort(nums);
        print(nums);
        int[] result = new int[2];
        int s = 0;
        int j = 0;
        for(int i = 0; i<nums.length-1; i++){
            if(nums[i]==nums[i+1]){
                s = nums[i];
                i++;
                result[j] = s;
                j++;
                if(j>1) break;
            }
        }
       // print(result);
        return result;
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
