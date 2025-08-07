package Recursion.Rec_Array;
import java.util.*;

public class display_num {
    static void print_num(int[] arr,int idx){
        //base case
        if(idx == arr.length){
            return;
        }
        //self work
        System.out.println(arr[idx]);
        //recursive work
        print_num(arr,idx+1);
    }
    public static void main(String[] args){
        System.out.println("Enter the size of the array : ");
        Scanner sc =new Scanner(System.in);
        int n =sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        print_num(arr,0);
    }
}
