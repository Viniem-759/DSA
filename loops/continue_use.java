package loops;

public class continue_use {
    public static void main (String [] args){
        for (int num=1;num<=50;num++){
            if (num%3==0){
                continue;
            }
            else{
                System.out.println(num);
            }
        }
    }
}
