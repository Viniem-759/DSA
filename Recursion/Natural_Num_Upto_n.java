package Recursion;
import java.util.*;
public class Natural_Num_Upto_n {
    static void PrintIncreasing(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        PrintIncreasing(n-1);
        System.out.println(n);
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n=sc.nextInt();
        PrintIncreasing(n);
    }
}
