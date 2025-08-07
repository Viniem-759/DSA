package Recursion;

import java.util.Scanner;

public class Sum_Of_Natural_num {
    static int Sum(int n){
        if(n==0 || n==1)
            return n;
        return Sum(n-1)+n;
    }
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the nth number upto which you to ");
        int n = sc.nextInt();
        System.out.println(Sum(n));
    }
}
