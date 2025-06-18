package Array.Two_pointers;
import java.util.*;

public class SortingZerosOnes_2 {
        static int [] swap(int[]arr,int left,int right){
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        return arr;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements in the array : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int left=0, right=n-1;
        while(left<right){

            if(arr[left]==1&&arr[right]==0){
                swap(arr,left,right);
            }
            if(arr[right]==1){
                right--;
            }
            if(arr[left]==0){
                left++;
            }
        }
        System.out.println("The sorted array of Os and 1s is : "+Arrays.toString(arr));
    }
}
