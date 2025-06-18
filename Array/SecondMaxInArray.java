package Array;

import java.util.*;

public class SecondMaxInArray {
    static int FindMax(int[] arr){
        int mx=Integer.MIN_VALUE;
        for (int j : arr) {
            if (j > mx) {
                mx = j;
            }
        }
        return mx;
    }
    static int FindSecondMax(int[] arr){
        int mx=FindMax(arr);
        for(int i=0;i<arr.length;i++){
            if(mx==arr[i])
                arr[i]=Integer.MIN_VALUE;
        }
        return FindMax(arr);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter element at index " + i + " :");
            arr[i] = sc.nextInt();
        }
        int result=FindSecondMax(arr);
        System.out.println("The second largext number is : "+result);
    }
}
