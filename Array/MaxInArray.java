package Array;
import java.util.*;

public class MaxInArray {
    int max(int[] arr){
        int num=arr[0];
        for(int i=1;i<arr.length;i++){
            if (num<arr[i]){
                num=arr[i];
            }
        }
        return num;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter the element in the array : ");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //  Static is not used while initializing max() function that is why we have to make object to call that function
        MaxInArray obj=new MaxInArray();
        int result=obj.max(arr);
        System.out.println("The maximum number is :"+result);
    }
}
