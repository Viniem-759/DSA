package Recursion;
import java.util.*;

public class fibonacci_Upto_n {
    static int Fibo_Upto_n(int n){
//        Base case
        if(n==0 || n==1){
            return n;
        }
        return Fibo_Upto_n(n-1) +Fibo_Upto_n(n-2);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the nth term upto which you want the fibonacci series :");
        int n = sc.nextInt();
        Fibo_Upto_n(n);
        for(int i=0;i<=n;i++){
            System.out.println(Fibo_Upto_n(i));
        }
    }
}
