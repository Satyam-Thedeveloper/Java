package labassignment_4;
class distance{
    int m;
    int cm;
    distance(){
        m=1;
        cm=50;
    }
    distance(int m){
        this.m=m;
        cm=0;
    }
    distance(int m,int cm){
        this.m=m;
        this.cm=cm;
    }
    distance add(distance d){
        distance d1=new distance(d.m+m+(d.cm+cm)/100,(d.cm+cm)%100);
        return d1;
    }
    void display(){
        System.out.println(m+"m "+cm+"cm");
    }

}
public class distance_add {
    public static void main(String[] args){
         distance d1=new distance(5,30);
         distance d2=new distance(3,80);
         distance d3=d1.add(d2);
         d3.display();
    }
}
