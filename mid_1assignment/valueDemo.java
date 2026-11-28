package mid_1assignment;

public class valueDemo {
    static void change(int x){
        x=100;
        System.out.println("inside method "+x);
    }
    public static void main(String[] args) {
        int a=20;
        System.out.println("before call "+a);
        change(a);
        System.out.println("after call "+a);
    }
}
