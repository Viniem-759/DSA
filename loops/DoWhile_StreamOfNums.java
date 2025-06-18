package loops;
import java.util.Scanner;
public class DoWhile_StreamOfNums {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int num;
        int sum=0;
        do{
            System.out.print("Enter the number to be added : ");
            num=sc.nextInt();
            if(num!=-1){
                sum=sum+num;
            }
        }while(num!=-1);
        System.out.println("The sum is "+ sum);
    }
}
