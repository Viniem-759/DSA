package Strings_StringBuilder;
import java.util.Scanner;

public class Pallindrome_1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the string to check if it is pallindrome or not : ");
        String s=sc.next();
        StringBuilder str= new StringBuilder(s);
        String gtr=str.reverse().toString();
        if(s.equals(gtr))
            System.out.print("It is a Pallindrom");
        else
            System.out.print("It is not a Pallindrom");
    }
}
