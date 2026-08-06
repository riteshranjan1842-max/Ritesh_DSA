package Maps_And_Sets;

import java.util.HashSet;
import java.util.TreeSet;

public class Sets_STL {
    static void main() {
        HashSet<Integer> set = new HashSet<>();
        set.add(77); set.add(88); set.add(65); set.add(1);
        set.add(90); set.add(11); set.add(9); set.add(3);
        System.out.println(set);
        System.out.println(set.remove(11));
        for(int i : set)
            System.out.print(i + " ");
//        System.out.println(set.size());
//        System.out.println(set);



//        TreeSet<Integer> set = new TreeSet<>();
//        set.add(77); set.add(88); set.add(65); set.add(1);
//        set.add(90); set.add(1); set.add(9); set.add(3);
//        System.out.println(set.size());
//        System.out.println(set.contains(90));
//        System.out.println(set);
    }
}
