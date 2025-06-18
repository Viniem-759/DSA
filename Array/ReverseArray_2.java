package Array;

import java.util.*;

public class ReverseArray_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i=0, j=arr.length-1, temp=0;
        for(i=0;i<=(i+j)/2;i++){
            temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            j--;
        }
        System.out.println("The reverse of the array is : "+Arrays.toString(arr));

    }
}
