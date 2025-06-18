package Array;
import java.util.*;
public class Loops_in_Array {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        //  Taking the size of the Array
        System.out.print("Enter the size of the Array : ");
        int n=sc.nextInt();
        //  Taking elements in Array
        int [] arr = new int [n];
        for(int i=0;i<n;i++){
            System.out.print("Enter the element at index "+i+": ");
            arr[i]=sc.nextInt();
        }
        //  Printing the elements in the Array
        for(int i=0;i<n;i++){
            System.out.println("The element at index "+i+" is: "+arr[i]);

        }
    }
}
