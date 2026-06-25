package OOPS;

class Fraction{
    int num;
    int den;
    Fraction(int num, int den){
        this.num = num;
        this.den = den;
        simplify();
    }
    void print(){
        System.out.println(num+"/"+den);
    }
    void divide(Fraction f){
        num = num*f.den + den*f.num;
        den *= f.den;
        simplify();
    }
    void simplify(){
       int gcd = hcf(num, den);
       num= num/gcd;
       den = den/gcd;
    }
    int hcf(int a, int b){
        if(a==0) return b;
        return hcf(b%a,a);
    }
}
public class FractionClass {
    static void main() {
        Fraction f1 = new Fraction(50, 100);
        f1.print();
        Fraction f2 = new Fraction(20, 100);
        f1.divide(f2);
        f1.print();
    }
}
