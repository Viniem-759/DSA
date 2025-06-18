package Number_System;
import java.util.Scanner;
public class Binary_to_Decimal {
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter valid binary number : ");
        int binary_num=sc.nextInt();
        int dec=0; // converted decimal number
        int pow=1; // 2 ^ 0 = 1 power of 2
        while(binary_num>0){
            int unit_digit=binary_num%10;
            dec +=(unit_digit*pow);
            binary_num /= 10;
            pow *=2;
        }
        System.out.println("The decimal number is : "+dec);
    }
}
