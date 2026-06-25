package OOPS;

public class Constructors {
    public static class Car{
        String name; // null
        int seats; // 0
        double length; // 0.0
        Car(){ // default constructor

        }
        Car(String name,int seats){
            this.name=name;
            this.seats=seats;
        }
          Car(int s, String n){
              name = n;
              seats = s;
          }
          void print(){
              System.out.println(seats+" "+name+" "+length);
          }
    }
    static void main() {
         Car c1  = new Car(5, "Kia Sonnet");
         c1.print();
         Car c2  = new Car(6, "Honda");
         c2.print();
         Car c3  = new Car();
         c3.name = "Bolero";
    }
}
