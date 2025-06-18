package Array;

import java.util.Scanner;

public class GreaterThanKey {
    void Greater(int[] arr,int key){
        int count=0;
        for (int i : arr) {
            if (key < i)
                count++;
        }
        if(count==0)
            System.out.println("No any element are greater than "+key);
        else
            System.out.println("Total number of element greater than "+key+" is : "+count);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter element in array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the key value :");
        int key = sc.nextInt();

        GreaterThanKey obj=new GreaterThanKey();
        obj.Greater(arr,key);
    }
}
