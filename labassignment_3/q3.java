package labassignment_3;
class Calculator{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a,double b,double c){
        return a+b+c;
    }
    int multiply(int a,int b){
        return a*b;
    }
    int multiply(int a,int b,int c){
        return a*b*c;
    }
    double multiply(double a,double b,double c){
        return (a*b*c);
    }

}
public class q3 {
    public static void main(String[] args){
        Calculator num1=new Calculator();
        System.out.println(num1.add(5,2));
        System.out.println(num1.add(5,2,10));
        System.out.printf("%.2f",num1.add(5.3,2.1,10.8));
        System.out.println(num1.multiply(5,2));
        System.out.println(num1.multiply(5,2,10));
        System.out.printf("%.2f",num1.multiply(5.3,2.1,10.8));
    }
}
