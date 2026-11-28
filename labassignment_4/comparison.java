package labassignment_4;
class student{
    int roll_no;
    double marks;
    student(int r,double m){
        roll_no=r;
        marks=m;
    }
    void comparemarks(student s){
        if(marks>s.marks){
            System.out.println("roll no="+roll_no+", has higher marks="+marks);
        }
        else if(marks<s.marks){
            System.out.println("roll n0="+s.roll_no+", has higher marks="+s.marks);
        }
        else{
            System.out.println("both student has equal marks="+marks);
        }
    }
    

}
public class comparison {
    public static void main(String[] args){
        student s1=new student(101, 80);
        student s2=new student(102, 70);
        s1.comparemarks(s2);
    }
}
