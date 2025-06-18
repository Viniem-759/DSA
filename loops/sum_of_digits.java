package loops;
import java.util.Scanner;
public class sum_of_digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int sum=0;
        while (num!=0){
            int rem = num%10;
            sum=sum+rem;
            num=num/10;
        }
        System.out.println("The sum of digits are : "+sum);
    }
}
