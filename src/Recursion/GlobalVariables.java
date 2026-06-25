package Recursion;

public class GlobalVariables {
    static int x = 10; // global
    static void main() {
    //    fun();
        x = 9;
        System.out.println(x);
        int x = 4;  // local
        System.out.println(x);
        x = 6;
        System.out.println(x);
    }
    public static void fun() {
        x = 20;
    }
}
