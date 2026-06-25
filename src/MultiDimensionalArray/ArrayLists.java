package MultiDimensionalArray;

import java.util.ArrayList;

public class ArrayLists {
    static void main() {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1); a.add(2); a.add(3); a.add(4); a.add(5); a.add(6);
        ArrayList<Integer> b = new ArrayList<>();
        b.add(1); b.add(2); b.add(3); b.add(4); b.add(5); b.add(6);
        ArrayList<Integer> c = new ArrayList<>();
        c.add(1); c.add(2);  c.add(4); c.add(5); c.add(6);

        arr.add(a);
        arr.add(b);
        arr.add(c);

       //System.out.println(arr);
//        for(int i = 0; i < arr.size();i++) {
//            for(int j = 0; j<arr.get(i).size();j++){
//                System.out.print(arr.get(i).get(j)+" ");
//            }
//            System.out.println();
//        }

        for(ArrayList<Integer> list : arr) {
            for(int ele : list){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
