//Given an array of numbers, compute the prefix sum to efficiently
// determine the cumulative sum of elements up to each index in same array.



package Array.Prefix_Sum;
import java.util.*;

public class Normal_PrefixSum{
    public int[] PrefixSum(int[] arr){
        for(int i=1;i<arr.length;i++){
            arr[i]=arr[i]+arr[i-1];
        }
        return arr;
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element : ");
        for(int i=0;i<n;i++){
            if(arr[i]==1|| arr[i]==0)
                arr[i]=sc.nextInt();
        }
//        Creating object for calling the prefix function.
        Normal_PrefixSum obj=new Normal_PrefixSum();
        int[] result=obj.PrefixSum(arr);
        System.out.println("The prefix Sum Array is "+Arrays.toString(result));
    }
}
