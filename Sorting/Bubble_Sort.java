package Sorting;

import java.util.Scanner;
import java.util.*;

public class Bubble_Sort {
//    Bubble Sort function
    static int[] Bubble(int[] arr){
        int n=arr.length;
        for(int i=0 ; i<n-1 ; i++){
            for(int j=0 ; j<n-i-1 ; j++){
                if(arr[j]>arr[j+1]){ 
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the element : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] result=Bubble(arr);
        System.out.println("The sorted array is : "+Arrays.toString(result));
    }
}
