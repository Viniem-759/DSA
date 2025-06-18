// Given an integer array arr, move all 0's to the end of it while maintaining the relative order of the non zero elements.
// Note that you must do this in-place without making a copy of the array.


package Sorting.Problem;

import java.util.*;

public class Swap_Zero_To_Last {
    static int[] ZeroToLast(int[] arr){
        int n = arr.length;
        boolean flag = false;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j]==0 && arr[j+1]!=0) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    flag = true;
                }
            }
            if (!flag)
                return arr;
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the element : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] result = ZeroToLast(arr);
        System.out.println("The array in which all the zeros are at last is : " + Arrays.toString(result));
        sc.close();
    }
}
