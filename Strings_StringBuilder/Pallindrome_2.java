package Strings_StringBuilder;

import java.util.Scanner;

public class Pallindrome_2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the string to check if it is pallindrome or not : ");
        String str=sc.next();
        int i=0;
        int j=str.length()-1;
        boolean flag=true;
        while(i<j){
            if((str.charAt(i)==(str.charAt(j)))){
                i++;
                j--;
            }
            else{
                flag=false;
                break;
            }
        }
        if(flag)
            System.out.print("It is a pallindrome");
        else
            System.out.print("It is not a pallindrome");
    }
}
