package Oops;
import java.sql.SQLOutput;
import java.util.Scanner;

class Algebra{
    int add(int a,int b) {
        int sum = a + b;
        return sum;
    }
}
public class SumByMethod {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int a=sc.nextInt();
        System.out.println("Enter the second number : ");
        int b=sc.nextInt();
        Algebra obj=new Algebra();

        System.out.println("The sum is "+obj.add(a,b));
    }
}
