package MultiDimensionalArray;

import java.util.ArrayList;

public class SpiralTransversingMatrix {
    static void main() {
        int[][] arr = {{1,2,3,4,5,6},{7,8,9,10,11,12},{13,14,15,16,17,18},{19,20,21,22,23,24},{25,26,27,28,29,30}};
    }
    public ArrayList<Integer> SpiralMatrix(int[][] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        int m =  arr.length;
        int n = arr[0].length;
        int fr = 0;
        int lr = m-1;
        int fc = 0;
        int lc = n-1;
        while(fr<=lr && fc<=lc){
            //right
            for(int j = fc; j<=lc; j++){
               list.add(arr[fr][j]);
            }
            if(fr>lr || fc>lc) break;
            fr++;
            //down
            for(int i = fr; i<=lr; i++){
               list.add(arr[i][lc]);
            }
            if(fr>lr || fc>lc) break;
            lc--;
            //left
            for(int j = lc; j>=fc; j--){
               list.add(arr[lr][j]);
            }
            if(fr>lr || fc>lc) break;
            lr--;
            //up
            for(int i = lr; i>=fr; i--) {
                list.add(arr[i][fc]);
            }
            fc++;
        }
        return list;
    }
}
