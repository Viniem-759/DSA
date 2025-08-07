package Recursion;

import java.util.*;

public class Natural_Num_n_To_1 {
    static void PrintDecreasing(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        PrintDecreasing(n-1);
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n=sc.nextInt();
        PrintDecreasing(n);
    }
}
