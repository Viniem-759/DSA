package Recursion;
import java.util.*;

public class factorial_Upto_n {
    static void Fact_Upto_n(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        Fact_Upto_n(n-1);
        System.out.println(n*(n-1));
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the nth term upto which you want the factorial :");
        int n = sc.nextInt();
        Fact_Upto_n(n);
    }
}
