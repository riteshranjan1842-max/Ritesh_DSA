package Recursion;

import java.util.ArrayList;

public class StringsBasicsMore {
    public static void main(String[] args) {
         String s = "Ritesh";
         change(s);
        System.out.println(s);

        String[] arr = {"Ritesh", "Santosh", "Hemant", "Preet"};
        ArrayList<String> list = new ArrayList<>();
        list.add("Ritesh");
        list.add("Santosh");
        list.add("Hemant");
        System.out.println(list);
        change2(list);
        System.out.println(list);
    }

    private static void change2(ArrayList<String> s) {
          s.add("Preet");
    }

    public static void change(String s){
        s = "Ranjan";
    }
}
