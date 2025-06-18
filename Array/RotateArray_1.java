package Array;

import java.util.*;

public class RotateArray_1 {
    static void rotate(int[] arr,int k){
        int n=arr.length;
        k=k%n;
        int j=0;
        int[] arr_2=new int[arr.length];
        for(int i=n-k;i<n;i++){
            arr_2[j++]=arr[i];
        }
        for(int i=0;i<n-k;i++){
            arr_2[j++]=arr[i];
        }
        System.out.println("The array "+k+" times rotation is : "+Arrays.toString(arr_2));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the number of times of rotation : ");
        int k=sc.nextInt();
        rotate(arr,k);
    }
}
