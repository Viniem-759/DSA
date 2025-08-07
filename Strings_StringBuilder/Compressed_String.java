/*
    The string should be compressed such that consecutive duplicates of characters are replaced with the character followed by the number of consecutive duplicates.
    i/p-> aaabbbbccddde
    o/p-> a3b4c2d3e
*/

package Strings_StringBuilder;
import java.util.Scanner;

public class Compressed_String {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = sc.nextLine();
        String ans = "";
        int i = 0;

        while(i < str.length()){
            int count = 0;
            char ch = str.charAt(i);

            for(int j = i; j < str.length(); j++){
                if(str.charAt(j) == ch){
                    count++;
                } else {
                    break;
                }
            }
            ans = ans + ch;
            if(count>1){
                ans+=count;
            }
            i += count; // ⬅ move past the compressed group
        }

        System.out.println("Compressed string: " + ans);
        sc.close();
    }
}