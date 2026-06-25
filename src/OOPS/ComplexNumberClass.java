package OOPS;

class ComplexNumber{
    int x;
    int y;
    ComplexNumber(int x, int y){
        this.x = x;
        this.y = y;
    }
    void print(){
        if(y<0){ System.out.println(x + " - " + (-y) + "i");}
        else System.out.println(x + " + " + y + "i");
    }
    void Add(int x, int y){
        this.x += x;
        this.y += y;
    }
    int Multiply(int x, int y){
        this.x *= x;
        this.y *= y;
        return (this.x + this.y);
    }

     void add(ComplexNumber c2) {
        x += c2.x;
        y += c2.y;
    }

    void multiply(ComplexNumber c2) {
       x = x*c2.x - y*c2.y;
       y = x*c2.y + y*c2.x;

    }
    void divide(ComplexNumber c2) {
        if(c2.x !=0) this.x /= c2.x;
        if(c2.y !=0) this.y /= c2.y;
    }
}
public class ComplexNumberClass {

    static void main() {
      ComplexNumber c = new ComplexNumber(3, -4);
      c.print();
      ComplexNumber c2 = new ComplexNumber(2,6);
      c2.print();
      c.add(c2);
      c.print();
      c.multiply(c2);
      c.divide(c2);
      c.print();
    }
}
