package Array.Prefix_Sum;

import java.util.*;

public class At_i_PrefixSuffix {
    public int[] PrefixSum(int[] arr) {
//        Creating a new Array to store prefix values
        int[] prefix = arr.clone();
        for (int i = 1; i < arr.length; i++) {
            prefix[i] += prefix[i - 1];
        }
        return prefix;
    }
    public static void main(){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
//        Creating object for calling the prefix function.
        At_i_PrefixSuffix obj=new At_i_PrefixSuffix();
        int[] Pref=obj.PrefixSum(arr);
        System.out.println("Enter the index number from where you want split : ");
//        Taking index as input check that index should be within the range of 1 and arr.length
        int index=sc.nextInt();
        if (index < 1 || index >= n) {
            System.out.println("Invalid index! Must be between 1 and " + (n - 1));
            return;
        }
        int leftSum = Pref[index - 1];  // Sum before index
        int rightSum = Pref[n-1] - Pref[index-1]; // Corrected logic // Instead of Pref[index-1]

        if (leftSum == rightSum) {
            System.out.println("Yes! The sum of elements before index " + index +
                    " equals the sum of elements after it.");
        }
        else{
            System.out.println("No! The sum of elements before index " + index +
                    " is not equals the sum of elements after it.");
        }
        sc.close();
    }
}