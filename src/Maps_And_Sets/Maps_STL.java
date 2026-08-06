package Maps_And_Sets;

import java.util.HashMap;
import java.util.TreeMap;

public class Maps_STL {
    static void main() {
        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("Ritesh", 20);
        map.put("Rishu", 30);
        map.put("Ranjan", 40);
        map.put("Saurav", 50);
        for(String key : map.keySet()) {
            System.out.println(key + " " + map.get(key));
        }

//        System.out.println(map + " " + map.size());
//        System.out.println(map.get("Rishu"));
//        System.out.println(map + " " + map.size());
    }
}
