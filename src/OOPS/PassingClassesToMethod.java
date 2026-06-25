package OOPS;

public class PassingClassesToMethod {
    public static class Car{
        int seats;
        String name;
        double length;
        String type;
        int torque;
        void print(){
            System.out.println(seats + " " + name + " " + length + "m " + type + torque +"nm");
        }
    }
    static void main() {
     Car c = new Car();
     c.length = 3.99;
     c.name = "Kia Sonet";
     c.seats = 5;
     c.torque = 178;
     c.type = "SUV";

     change(c);

        System.out.println(c.seats);
        c.print();
    }
    public static void change(Car c){
        c.seats = 4;
    }
}
