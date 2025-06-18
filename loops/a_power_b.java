package loops;

import java.util.Scanner;

public class a_power_b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();
        int ans=1;
        for (int i=1;i<=b;i++){
            ans=ans*a;
        }
        System.out.println("The a to the power b is : "+ans);
    }
}
