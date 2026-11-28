package mid_1assignment;
class Number{
    int value;
}
public class pro_3 {
    static void swap(int a,int b){
        int temp=a;
        a=b;
        b=temp;
    }
    static void swap(Number n1,Number n2){
        int temp=n1.value;
        n1.value=n2.value;
        n2.value=temp;

    }
    public static void main(String[] args) {
        int x=10;
        int y=20;
        System.out.println(x+" "+y);
        swap(x,y);
        System.out.println(x+" "+y);
        Number n1=new Number();
        n1.value=10;
        Number n2=new Number();
        n2.value=20;
        System.out.println(n1.value+" "+n2.value);
        swap(n1,n2);
        System.out.println(n1.value+" "+n2.value);




    }
}
