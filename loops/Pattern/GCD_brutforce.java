package loops.Pattern;

import java.util.Scanner;

public class GCD_brutforce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int num1 = sc.nextInt();
        System.out.print("Enter the first number : ");
        int num2=sc.nextInt();
        int smallest_num=0;
        if(num1>num2)
            smallest_num=num2;
        else
            smallest_num=num1;
        for(int i=smallest_num;i>0;i--){
            if(num1 % i == 0 && num2 % i == 0){
                System.out.println(i);
                break;
            }
        }
    }
}
