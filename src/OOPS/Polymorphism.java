package OOPS;

public class Polymorphism {
    public static class Dog{
        void speaks(){
            System.out.println("bark bark");
        }
    }
    public static class Cat{
        void speaks(){
            System.out.println("Meow meow");
        }
    }
    public static class Human{
        void speaks(){
            System.out.println("Hello");
        }
    }
    static void main() {
        Dog d = new Dog();
        Cat c = new Cat();
        Human h = new Human();
        d.speaks();
        c.speaks();
        h.speaks();
    }
}
