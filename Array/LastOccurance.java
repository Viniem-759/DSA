package Array;

import java.util.*;

public class LastOccurance {

    static void Occur(int[] arr,int key){
        int index=-1;
        for(int i=0;i<arr.length;i++){
            if(key==arr[i])
                index=i;
        }
        if(index==-1)
            System.out.println("The element not found.");
        else
            System.out.println("The last occurrence of "+key+" is at index :"+index);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter element at index " + i + " :");
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the number you want to check the last occurrence of :");
        int key = sc.nextInt();
        Occur(arr,key);
    }
}
