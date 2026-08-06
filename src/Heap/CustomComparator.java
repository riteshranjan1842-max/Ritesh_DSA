package Heap;

import java.util.Arrays;

class Student implements Comparable<Student>{
    String name;
    int rno;
    double cgpa;
    public Student(String name, int rno, double cgpa) {
        this.name = name;
        this.rno = rno;
        this.cgpa = cgpa;
    }
    public int compareTo(Student s) {
        return Integer.compare(s.rno, this.rno);
    }
}
public class CustomComparator {
    static void main() {
         Student s1 = new Student("Ritesh", 200,8.3);
         Student s2 = new Student("Shahid", 49,8.9);
         Student s3 = new Student("Vikash", 52,7.0);
         Student s4 = new Student("Shashi", 99,8.4);
         Student s5 = new Student("Aditya" , 8, 9.9);
        Student[] arr = {s1,s2,s3,s4,s5};
        Arrays.sort(arr);
        for(Student i : arr){
            System.out.println(i.name + " " +  i.rno + " " + i.cgpa);
        }
    }
}
