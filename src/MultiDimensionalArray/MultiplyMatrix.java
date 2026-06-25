package MultiDimensionalArray;

import java.util.ArrayList;

public class MultiplyMatrix {
    static void main() {
        int[][] mat1 = {{1,2},{3,4}};
        int[][] mat2 = {{1,2},{3,4}};

    }
    public ArrayList<ArrayList<Integer>> multiply(int[][] mat1, int[][] mat2) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for(int i = 0; i<mat1.length; i++){
            int c = 0;
            result.add(new ArrayList<>());
            for(int j = 0; j<mat1[0].length; j++){
                int sum = 0;
                  for(int k = 0; k<mat2[0].length;k++){
                     sum += mat1[i][k]*mat2[k][j];
                  }
                result.get(i).add(sum);
            }
        }
        return result;
    }
}
