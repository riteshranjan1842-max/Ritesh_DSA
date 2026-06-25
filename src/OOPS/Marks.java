package OOPS;

public class Marks {
    public static class StudentData{
        String name;
        int rno;
        int[] marks;
        StudentData(int s){
            marks = new int[s];
        }

    }
    static void main() {
      StudentData s1 = new StudentData(3);
      StudentData s2 = new StudentData(4);
      s1.marks[0] = 78;
      s1.marks[1] = 90;
      s1.marks[2] = 80;

    }
}
