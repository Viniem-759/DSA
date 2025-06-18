// Solve for S= 1-2+3-4....n

package loops;
import java.util.Scanner;
public class series_odd_even {
    public static void main(String[] args) {
        System.out.print("Enter the nth term : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans=0;
        for (int i=1;i<=n;i++){
            if (i%2==0){
                ans=ans-i;
            }
            else{
                ans=ans+i;
            }
        }
        System.out.print("The answer is : "+ans);
    }
}
