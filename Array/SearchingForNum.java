package Array;
import java.util.*;

public class SearchingForNum {

    void Search(int[] arr, int key) {
        int i;
        int index = -1;
        for (i = 0; i < arr.length; i++) {
            if (key == arr[i]) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            System.out.println("The key element " + key + " is found at index " + index);
        } else {
            System.out.println("The key element was not found.");
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the element at index " + i + " :");
            arr[i] = sc.nextInt();

        }
        System.out.println("Enter the key element you want to search : ");
        int key = sc.nextInt();
        SearchingForNum obj = new SearchingForNum();
        obj.Search(arr, key);
        sc.close();

    }
}
