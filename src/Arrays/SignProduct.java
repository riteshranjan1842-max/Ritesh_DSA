package Arrays;

public class SignProduct {
    static void main() {
        int[] nums = {9,72,34,29,-49,-22,-77,-17,-66,-75,-44,-30,-24};
        System.out.println(arraySign(nums));
    }
    public static int arraySign(int[] nums) {
        int s = 0;
        int z = 0;
        for(int i = 0; i<nums.length; i++){
           if(nums[i]<0) s++;
           if(nums[i]==0) z++;
        }
        return signFunc(s,z);
    }
    public static int signFunc(int x, int y){
        if(y>0) return 0;
        else if(x%2==0) return 1;
        else return -1;
    }
}
