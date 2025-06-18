package Array;
import java.util.*;

public class RepetitionOfNum {
    static void Repeat(int[] arr, int key){
        int count=0;
        for (int i : arr) {
            if (key == i)
                count++;
        }
        if(count==0)
            System.out.println("The element not found");
        else
            System.out.println("The total num of occurrence of "+key+" is :"+count);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n=sc.nextInt();
        int[] arr =new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter element at index "+i+" :");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the number you want to check the repetition of :");
        int key=sc.nextInt();
        Repeat(arr,key);
        sc.close();
    }
}
