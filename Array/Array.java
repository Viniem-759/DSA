package Array;

class CreatingArray {
    void DemoArray(){
        int [] array = new int[10];
        array[0] =5;
        array[1] =6;
        array[2] =7;
        System.out.println(array[0]+" "+array[1]);

    }

}
public class Array{
    public static void main(String[] args) {
        CreatingArray obj=new CreatingArray();
        obj.DemoArray();
    }
}
