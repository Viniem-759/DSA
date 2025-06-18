package Array;

import java.util.Arrays;
import java.util.Scanner;

public class MaxMinArray {
    static int[] MaxMin (int[] arr){
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        int[] ans={arr[0],arr[arr.length-1]};
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements in the array : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result=MaxMin(arr);
        System.out.println("Smallest element is : "+result[0]);
        System.out.println("Largest element is : "+result[1]);
    }
}
