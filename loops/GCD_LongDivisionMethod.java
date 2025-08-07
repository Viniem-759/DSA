package loops;

import java.util.Scanner;

public class GCD_LongDivisionMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int x = sc.nextInt();
        System.out.print("Enter the first number : ");
        int y = sc.nextInt();
        while(x%y!=0){
            int rem=x%y;
            x=y;
            y=rem;
        }
        System.out.print(y);
    }
}