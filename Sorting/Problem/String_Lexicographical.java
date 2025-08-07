// Given an array of names of fruits, you are supposed to sort it in lexicographical order using the Selection Sort algorithm.
//Input:
//["papaya", "lime", "watermelon", "apple", "mango", "kiwi"]



package Sorting.Problem;

import java.util.*;

public class String_Lexicographical {
    static String[] Compare(String[] fruit){
        int n= fruit.length;
        for(int i=0;i<n-1;i++){
            int min_index=i;
            for(int j=i+1;j<n;j++){
                if(fruit[j].compareTo(fruit[min_index])<0){
                    min_index=j;
                }
            }
            String temp=fruit[i];
            fruit[i]=fruit[min_index];
            fruit[min_index] = temp;
        }
        return fruit;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] fruit = new String[n];
        System.out.println("Enter the element : ");
        for (int i = 0; i < n; i++) {
            fruit[i] = sc.nextLine();
        }
        String[] result = Compare(fruit);
        System.out.println("The array in which all the zeros are at last is : " + Arrays.toString(result));
        sc.close();
    }
}
