package Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Optimize_Bubble_sort {
    static int[] Bubble(int[] arr) {
//        Use of flag for checking array is sorted or not at every iteration
//        This removes unnecessary iteration even if array is already sorted.
        int n = arr.length;
        boolean flag = false;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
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

    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the element : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] result = Bubble(arr);
        System.out.println("The sorted array is : " + Arrays.toString(result));
        sc.close();
    }
}
