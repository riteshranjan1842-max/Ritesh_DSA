package Strings;

public class PassingStringToMethod {
    static void main() {
        String str1 = "Hello";
        System.out.println(str1);
        change(str1);
        System.out.println(str1);
    }
    public static void change(String s){
        s = "Stranger Things";
    }
}
