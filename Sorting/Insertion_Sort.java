package Sorting;
import java.util.*;

public class Insertion_Sort {
    static int[] Insertion(int[] arr){
        int n = arr.length;
        for(int i=1;i<n;i++){
            int j=i;
            // Shift elements to the right until the correct position is found
            while(j>0 && arr[j]<arr[j-1]){
                int temp =arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
        }
        return arr;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element in the array : ");
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        int[] result= Insertion(arr);
        System.out.println("The sorted array by the method of Insertion sort is : "+Arrays.toString(result));
        sc.close();
    }
}
