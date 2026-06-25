package OOPS;

import java.util.Scanner;

public class UserDefinedDataType {
    public static class Student{
        String name;
        int rno;
        double cgpa;
        void print(){
            System.out.println(name+" "+rno+" "+cgpa);
        }
    }
    static void main() {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        s1.name = "Ritesh";
        s1.rno = 3919;
        s1.cgpa = 7.0;
        //System.out.println(s1.name + " " + s1.rno + " " + s1.cgpa);
        s1.print();

        Student s2 = new Student();
        s2.name = "Rishu";
        s2.rno = 9;
        s2.cgpa = 8.0;
//        System.out.println(s2.name + " " + s2.rno + " " + s2.cgpa);
        s2.print();

        Student s3 = new Student();
        s3.name = "Raghav";
        s3.rno = 90;
        s3.cgpa = 6.0;
//       System.out.println(s3.name + " " + s3.rno + " " + s3.cgpa);
        s3.print();
    }
}
