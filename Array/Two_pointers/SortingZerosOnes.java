package Array.Two_pointers;
import java.util.*;

public class SortingZerosOnes {
    static int count(int[] arr,int k){
        int c=0;
        for(int i: arr){
            if(i==k)
                c++;
        }
        return c;
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element in the array(Only in 0s and 1s) : ");
        for(int i=0;i<n;i++){
            if(arr[i]==1|| arr[i]==0)
                arr[i]=sc.nextInt();
        }
        int ct=count(arr,0);

        for(int i=0;i<ct;i++){
            arr[i]=0;
        }
        for(int i=ct;i<n;i++){
            arr[i]=1;
        }
        System.out.println("The sorted array with only 0s and 1s is : "+Arrays.toString(arr));
    }
}