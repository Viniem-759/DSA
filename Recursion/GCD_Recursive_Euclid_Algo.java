package Recursion;

import java.util.*;

public class GCD_Recursive_Euclid_Algo {
    //    According to Euclid Algo :
    //    gcd(x,y) = gcd(y , x%y)
    //    gcd(x,0) = x

    static int gcd(int x,int y){
        if (y==0)
            return x;
        return gcd(y,x%y);   //No self work is being done
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int x = sc.nextInt();
        System.out.print("Enter the first number : ");
        int y = sc.nextInt();
        System.out.print(gcd(x,y));
    }
}
