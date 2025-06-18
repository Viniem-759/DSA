package Oops;

class Student {
    int roll_no;
    String name;
}
public class Main{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.roll_no=1;
        s1.name="Ausaf";
        System.out.println("Name="+s1.name);
        System.out.println("Roll="+s1.roll_no);
        Student s2 = new Student();
        s2.roll_no=2;
        s2.name="Deep";
        System.out.println("Name="+s2.name);
        System.out.println("Roll="+s2.roll_no);
    }
}
