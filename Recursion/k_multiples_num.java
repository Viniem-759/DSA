package Recursion;

import java.util.Scanner;

public class k_multiples_num {
//    if we want to print inside recursion
//    static void multiples(int num,int k){
//        if(k==0)
//            return ;
//        multiples(num,k-1);
//         System.out.println(num*k);
//    }
    static int multiples(int num,int k){
        if(k==0)
            return k;
        return multiples(num,k-1)+num;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number for which you want the multiples of : ");
        int num = sc.nextInt();
        System.out.println("Multiples upto :");
        int k = sc.nextInt();
        for(int i=1;i<=k;i++){
            System.out.println(multiples(num,i));
        }
    }
}

