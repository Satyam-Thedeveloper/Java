package labassignment_3;
class Rectangle{
    double length;
    double width;
    Rectangle(){
        length=1;
        width=1;
    }
    Rectangle(double side){
        length=side;
        width=side;
    }
    Rectangle(double len,double wid){
        length=len;
        width=wid;
    }
    void area(){
        System.out.println("area= "+length*width);
    }
    void perimeter(){
        System.out.println("perimeter= "+2*(length+width));
    }

}
public class q2 {
    public static void main(String[] args){
        Rectangle r1=new Rectangle();
        Rectangle r2=new Rectangle(5);
        Rectangle r3=new Rectangle(10,10);
        r1.area();
        r2.area();
        r3.area();
        r1.perimeter();
        r2.perimeter();
        r3.perimeter();
    }
}
