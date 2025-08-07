package Recursion;
import java.util.*;

public class Number_Of_Digits {
    static int Count(int n){
        if(n>=0&&n<=9)
            return 1;
        return Count(n/10)+1;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        System.out.println(Count(n));
    }
}
