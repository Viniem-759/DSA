package Array;
import java.util.*;
public class SortedOrNot {
    void CheckForSort(int[] arr) {
//        Empty array is also sorted array
        boolean sorted= true;
//        This loop only checks for Unsortedness because we have already assume that the array is sorted by doing (boolean sorted=true;)
        for (int i = 0; i < arr.length-1; i++) {
                if (arr[i] > arr[i+1]) {
                    sorted =false;
                    break;
                }
        }
        if(sorted)
            System.out.println("The array is sorted");
        else
            System.out.println("The array is not sorted");


    }


    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the Array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements in the array : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        SortedOrNot obj=new SortedOrNot();
        obj.CheckForSort(arr);
    }
}
