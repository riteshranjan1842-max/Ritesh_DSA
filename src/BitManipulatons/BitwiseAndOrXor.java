package BitManipulatons;

public class  BitwiseAndOrXor {
    static void main() {
        System.out.println(51 & 42);
        System.out.println(51 | 42);

        int x = 100;
        System.out.println(~x); // 1s compliment
        System.out.println(-x-1);
        System.out.println(~x + 1); // 2s compliment
        System.out.println(-x); // 2s compliment
    }
}
