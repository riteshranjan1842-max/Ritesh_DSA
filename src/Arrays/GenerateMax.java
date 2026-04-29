package Arrays;

public class GenerateMax {
    static void main() {
           int m =   getMaximumGenerated(7);
        System.out.println(m);
    }
    public static int getMaximumGenerated(int n) {
        int[] nums = new int[n+1];
        nums[0] = 0;
        nums[1] = 1;
        if(n==2) return 1;
        for(int i = 1; 2*i+1<n+1; i++){
           // if(2*i==n || 2*i+1==n) break;
            nums[2*i] = nums[i];
            nums[2*i+1] = nums[i] + nums[i+1];

        }
        int max = Integer.MIN_VALUE;
        for(int ele : nums){
            if(ele>max) max = ele;
        }
        print(nums);
        return max;
    }
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
    }
}
