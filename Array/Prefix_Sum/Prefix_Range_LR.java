//  Given an array and multiple queries, each specifying a range [L, R],
//  find the sum of elements within that range efficiently using prefix sums.


package Array.Prefix_Sum;
import java.util.Scanner;

public class Prefix_Range_LR {

    static int[] PrefixSum(int[] arr){
        for(int i=2;i<arr.length;i++){
            arr[i]=arr[i]+arr[i-1];
        }
        return arr;
    }
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
//        Array size is n+1 because of 1 based indexing. So we have the length by 1 i.e n+1
        int[] arr = new int[n+1];
        System.out.print("Enter the element : ");
        for (int i = 1; i <= n; i++) {
                arr[i] = sc.nextInt();
        }

//Calling PrefixSum() function
        int[] PrefixSumArray=PrefixSum(arr);
//  Taking q number of queries which L and R are taking as an input.
//  After that we are using Prefix Sum Array to find sum from range l to r.
        System.out.print("Enter the number of query : ");
        int q=sc.nextInt();
        for(int i=1;i<=q;i++){
            System.out.println("Enter the starting point of the array: ");
            int l = sc.nextInt();
            System.out.print("Enter the ending point of the array: ");
            int r = sc.nextInt();

            int Ans =PrefixSumArray[r]-PrefixSumArray[l-1];
            System.out.print("The answer for l = "+l+" and r = "+r+" is : "+Ans);
        }
    }
}
