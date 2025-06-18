package Number_System;
import java.util.Scanner;
public class Decimal_to_Binary {
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter valid decimal number : ");
        int decimal_num = sc.nextInt();
        int ans=0;
        int pow = 1; // powers of 10
        while(decimal_num>0){
            int parity = decimal_num % 2;
            ans += (parity * pow);
            pow *= 10;
            decimal_num /= 2;
        }
        System.out.println("The decimal number is : "+ans);
    }
}
