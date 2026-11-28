package mid_1assignment;
 class Number{
    int value;
 }
public class Demo {
    static void change(Number n){
        n.value=100;
    }
    public static void main(String[] args) {
        Number n1=new Number();
        n1.value=20;
        System.out.println(n1.value);
        change(n1);
        System.out.println(n1.value);

    }
    
}
