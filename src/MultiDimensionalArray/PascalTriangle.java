package MultiDimensionalArray;
import java.lang.reflect.Array;
import java.util.List;
import java.util.ArrayList;

public class PascalTriangle {
    static void main() {
        generate(10);
        // print(generate(5));
    }
    public static ArrayList<ArrayList<Integer>> generate(int numRows) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for(int i = 0; i<numRows; i++){
            result.add(new ArrayList<Integer>());
            for(int j = 0; j<=i; j++){
               if(j==0 || j==i) result.get(i).add(1); //arr[i][j] = 1
                else {
                   int sum = result.get(i-1).get(j) + result.get(i-1).get(j-1); // sum = arr[i-1][j] + arr[i-1][j-1]
                  result.get(i).add(sum);
               }
            }

        }
        print(result);
        return result;
    }
    public static void print(ArrayList<ArrayList<Integer>> result){
        for(ArrayList<Integer> list : result) {
            for(int ele : list){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
