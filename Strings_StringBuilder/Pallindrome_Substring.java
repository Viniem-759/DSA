package Strings_StringBuilder;

import java.util.Scanner;

public class Pallindrome_Substring {
    static boolean isPallindrome(String str){
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = sc.next();
        int count =0;
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                if(isPallindrome(str.substring(i,j))==true){
                    count++;
                }
            }
        }
        System.out.println("The total number of palindrome substring in : "+count);
    }
}
