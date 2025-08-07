package Recursion;
import java.util.*;

public class Sum_Of_Digits {
    static int Sum(int n){
        if(n>=0&&n<=9)                  // If the number is between 0 and 9 i.e single digit it will directly return
            return n;
        return Sum(n/10)+n%10;      // n%10 is the last number & Sum(n/10) is finding sum of all number except last one. So, we are adding both to find total sum.
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        System.out.println(Sum(n));
    }
}
