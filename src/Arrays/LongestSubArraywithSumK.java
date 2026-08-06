package Arrays;

public class LongestSubArraywithSumK {
    static void main() {
        int arr[] = {1,2,3};
        System.out.println(maxLength(arr,5));
    }
    public static int maxLength(int[] arr, int m) {
        int maxLen  = 0;
        for(int i = 0; i<arr.length; i++){
            int sum = 0;
            for(int j = i; j<arr.length; j++) {
                sum += arr[j];
                if(sum==m) maxLen = Math.max(maxLen, j-i+1);
            }
        }
        return maxLen;
    }
}
