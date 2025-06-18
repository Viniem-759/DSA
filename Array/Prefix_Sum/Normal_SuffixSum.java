package Array.Prefix_Sum;
import java.util.*;

public class Normal_SuffixSum {
    public int[] SuffixSum(int[] arr) {
        for (int i = arr.length - 2; i >= 0; i--) {
            arr[i] = arr[i] + arr[i + 1];
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Creating object for calling the suffix function
        Normal_SuffixSum obj = new Normal_SuffixSum();
        int[] result = obj.SuffixSum(arr);
        System.out.println("The suffix Sum Array is " + Arrays.toString(result));
    }
}