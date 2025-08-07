/*  Given a string, the task is to toggle all the
  characters of the string i.e to convert Upper case to Lowwer case and vise versa.
  i/p- PhysICS
  o/p- pHYSics
*/
package Strings_StringBuilder;
import java.util.Scanner;
public class ChangeCase_String {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String : ");
        String str =sc.next();
//        StringBuilder str=new StringBuilder(s); -> We can use this to use string as stringbuilder and after work we again return strng not string builder.
        for(int i=0;i<str.length();i++){
            boolean flag=true;
            char ch=str.charAt(i);
            int asci=(int)ch;
            if(asci>=97){
                flag=false;
            }
            if(flag==true){
                asci = asci+32;
                char dh=(char)asci;
                str=str.substring(0,i)+dh+str.substring(i+1);
            }
            else{
                asci = asci-32;
                char dh=(char)asci;
                str=str.substring(0,i)+dh+str.substring(i+1);
            }
        }
        System.out.println(str);
    }
}
