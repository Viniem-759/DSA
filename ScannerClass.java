import java.util.Scanner;
public class ScannerClass {
    public static void main(String[] args) {
        // Creating object
        Scanner sc = new Scanner(System.in);
        // Accepting Integer
        System.out.println("Enter your lucky number : ");
        int num_1=sc.nextInt();
        // Accepting String using next()
        System.out.println("Enter your name : ");
        String name_1=sc.next();
        sc.nextLine();
        // Accepting String using nextLine()
        System.out.println("Enter your College name : ");
        String name_2=sc.nextLine();
        // Printing values
        System.out.println("The entered number is " + num_1);
        System.out.println("Your name is " + name_1);
        System.out.println("Your college's name is " + name_2);
    }
}
