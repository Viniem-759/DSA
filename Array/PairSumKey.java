package Array;
import java.util.*;
public class PairSumKey {

    int Check(int[] arr, int key){
        int count=0;
        for (int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if (arr[i]+arr[j]==key){
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n =sc.nextInt();
        System.out.println("Enter the elements in the array :");
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the key you want to check : ");
        int key=sc.nextInt();
        PairSumKey obj=new PairSumKey();
        int ans=obj.Check(arr,key);
        System.out.println("The total number of pair sums to the key is "+ans);
    }
}
