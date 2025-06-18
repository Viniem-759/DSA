
package Array.Two_pointers;
import java.util.*;
public class NonDecreasing_square {

    // Function to return squares of elements in non-decreasing order
    static int[] sortedSquares(int[] arr) {
        int n = arr.length;
        int left = 0, right = n - 1;
        int[] ans = new int[n];
        int k = 0;

        while (left <= right) {
            if (Math.abs(arr[left]) > Math.abs(arr[right])) {
                ans[k++] = arr[left] * arr[left];
                left++;
            } else {
                ans[k++] = arr[right] * arr[right];
                right--;
            }
        }

        // Reverse the array as the elements are in non-increasing order
        reverse(ans);
        return ans;
    }

    // Function to reverse an array
    static void reverse(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    // Sample usage
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element in the array(Only in 0s and 1s) : ");
        for(int i=0;i<n;i++){
            if(arr[i]==1|| arr[i]==0)
                arr[i]=sc.nextInt();
        }
        int[] result = sortedSquares(arr);

        // Print the final non-decreasing squared array
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}