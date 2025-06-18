package loops;
import java.util.Scanner;
public class While_StreamOfNums {
    public static void main(String[] args) {
        System.out.print("Enter the number to be added : ");
        Scanner sc = new Scanner (System.in);
        int num=sc.nextInt();
        int sum=0;
        while(num!=-1){
            System.out.print("Enter the number to be added : ");
            num=sc.nextInt();
            sum=sum+num;
        }
        System.out.println("The sum is "+ sum);
    }
}
