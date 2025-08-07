package Recursion;
import java.util.*;
public class factorial {
    static int Fact(int n){
        if(n==0){
            return 1;
        }
        int smallAns=Fact(n-1);   // finding small answer ie n-1
        return n * smallAns;         // multiplying small answer to n to get final answer
                                     //             Or
                                     //      return n * Fact(n-1);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number for which you want the factorial :");
        int n = sc.nextInt();
        System.out.println("The factorial of"+n+" is :"+Fact(n));
    }
}
