package Recursion;

import java.util.Scanner;

public class nth_fibonacci {
    static int Fibo(int n){
        if(n==0 || n==1)
            return n;
        return Fibo(n-1)+Fibo(n-2);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the nth term upto which you want the fibonacci series :");
        int n = sc.nextInt();
        Fibo(n);
        System.out.println(Fibo(n));
    }
}
