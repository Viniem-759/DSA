/*Write a Java program to reverse each word in a sentence without changing the order of the words
  i/p -> I am an online educator
  o/p -> I ma na rotacude
*/

package Strings_StringBuilder;
import java.util.*;

public class Word_Reverse_in_sentance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String ans ="";
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            char ch=str.charAt(i);
            if(ch !=' '){
                sb.append(ch);
            }
            if(ch==' ' || i ==str.length()-1){
                sb.reverse();
                ans=ans+sb;
                ans=ans+" ";
                sb.delete(0,sb.length());
            }
        }
        System.out.println(ans);
        sc.close();
    }
}
