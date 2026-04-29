package Strings;

public class InterningNew {
    static void main() {
        String s1 = new String("Raghav");
        String s2 = new String("Raghav");
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
    }
}
