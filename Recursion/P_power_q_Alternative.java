package Recursion;
import java.util.*;

public class P_power_q_Alternative {
    static int power(int p, int q){
        if(q==0)
            return 1;
        if (q%2==0)
            return power(p,q/2)*power(p,q/2);
        else
            return power(p,q/2)*power(p,q/2)*p;    // This method reduces time complexity to O(log n).
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of P : ");
        int p = sc.nextInt();
        System.out.println("Enter the value of Q :");
        int q = sc.nextInt();
        System.out.println(power(p,q));
    }

}
