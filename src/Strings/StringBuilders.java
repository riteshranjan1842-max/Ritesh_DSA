package Strings;

public class StringBuilders {
    static void main() {
        String str = "Modi";

        StringBuilder s = new StringBuilder();

        System.out.println(s);
        s.append("Ranjan");
        System.out.println(s);
        s.setCharAt(1,'o');
        System.out.println(s);
        s.deleteCharAt(1);
        System.out.println(s);
        String t = s.toString();
        System.out.println(t);
        s.insert(1,'i');
        s.reverse();
        System.out.println(s);

    }
}
