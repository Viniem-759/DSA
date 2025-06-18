public class SwapByDiffrence {
    public static void main(String [] args){
        int a=10;
        int b=5;
        System.out.println("Before swapping the elements are : a= "+a+" & b= "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping the elements are : a= "+a+" & b= "+b);
    }
}
