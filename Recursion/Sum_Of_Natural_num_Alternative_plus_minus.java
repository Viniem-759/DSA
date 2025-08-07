package Recursion;

import java.util.Scanner;

public class Sum_Of_Natural_num_Alternative_plus_minus {
    static int Sum(int n){
        if(n==0 || n==1)
            return n;
        if(n%2==0)
            return Sum(n-1)-n;      //If n is even f(n)-n, assume that Sum(n-1) will give absolutly correct answer
        else
            return Sum(n-1)+n;      //If n is odd f(n)-n
    }
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the nth number upto which you to ");
        int n = sc.nextInt();
        System.out.println(Sum(n));
    }
}
