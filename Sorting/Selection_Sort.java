package Sorting;
import java.util.*;
public class Selection_Sort {
    static int[] Selection(int[] arr){
        int n= arr.length;
        for(int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min_index]){
                    min_index=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[min_index];
            arr[min_index] = temp;
        }
        return arr;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n = sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements in the array : ");
        for(int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        int[] result = Selection(arr);
        System.out.println("The sorted array by Selection Sort is "+Arrays.toString(result));
        sc.close();
    }
}
