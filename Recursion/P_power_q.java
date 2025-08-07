package Recursion;
import java.util.*;

public class P_power_q {
    static int power(int p, int q){
        if(q==0)
            return 1;
        if(p==0 || p==1)
            return p;
        return power(p,q-1)*p;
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
