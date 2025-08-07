/*  Given a string, the task is to toggle all the
  characters of the string i.e to convert Upper case to Lowwer case and vise versa.
  i/p- PhysICS
  o/p- pHYSics
*/

package Strings_StringBuilder.StringBuilder;
import java.util.*;

public class Change_Case {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder str=new StringBuilder(sc.nextLine());
        //toggle
        for(int i=0;i<str.length();i++){
            boolean flag=true; // true->Capital
            char ch= str.charAt(i);
            int asci = (int)ch;
            if(asci>=97)  // small
                flag= false;
            if(flag==true){
                asci+=32;
                char dh =(char)asci;
                str.setCharAt(i,dh);
            }
            else{
                asci -=32;
                char dh = (char)asci;
                str.setCharAt(i,dh);
            }
        }
        System.out.println(str);
    }
}
