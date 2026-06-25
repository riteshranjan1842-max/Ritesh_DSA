package OOPS;
class Students{
    String name; // null
    private int rno ; // 0
    double cgpa; // 0.0
    void print(){ // getter

        System.out.println(name + " " + rno + " " + cgpa);
    }
    int getRno(){
        return rno;
    }
    void setRno(int x){
      rno = x;
    }

}
public class PrivateKeyword {

    public static void main(String[] args) {
          Students s1 = new Students();
      //    s1.print();
          s1.cgpa = 9.0;
          s1.name = "Ritesh";
        //  s1.rno = 45; //error
        System.out.println(s1.getRno());
        s1.setRno(23);
        System.out.println(s1.getRno());

    }
}
