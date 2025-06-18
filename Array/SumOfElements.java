package Array;
import java.util.Scanner;

public class SumOfElements {
    //  Static is used while initializing sum() function that is why we do not have to make object to call this function.
    static int sum(int[]arr){
        int add=0;
        for(int i=0;i<arr.length;i++){
            add=add+arr[i];
        }
        return add;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n = sc.nextInt();
        int[] arr = new int [n];
        System.out.println("Enter the elements : ");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
//        Do not need to create object because of the static sum() function
        int result = sum(arr);
        System.out.println("The sum of all the number in the array is : "+result);
        sc.close();
    }
}

