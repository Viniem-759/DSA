package loops;
import java.util.Scanner;
public class While_sum_natural_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number upto which you want to print : ");
        int num = sc.nextInt();
        int sum=0;
        int i=1;
        while(i<=num){
            System.out.println(i);
            sum=sum+i;
            i++;
        }
        System.out.println("Sum is " +sum);
    }
}
