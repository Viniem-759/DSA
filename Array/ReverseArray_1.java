package Array;
import java.util.*;

public class ReverseArray_1 {
    int [] Reverse(int[] arr){
        int j=0;
        int [] arr2=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
                arr2[j++]=arr[i];
        }
        return arr2;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[6];
        System.out.print("Enter any six numbers in array : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        ReverseArray_1 obj=new ReverseArray_1();
        int [] result=obj.Reverse(arr);
        System.out.print("The reverse of the numbers in array : "+Arrays.toString(result));

    }
}
