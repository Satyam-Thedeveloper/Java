package labassignment_3;

class Student{
    int roll_no;
    int marks;
    char ch;
    Student(int r,int m){
        roll_no=r;
        marks=m;
    }
    void display(){
        System.out.println("roll_no:"+roll_no);
        System.out.println("marks:"+marks);
        System.out.println("grade:"+ch);
    }
    void find_grade(){
        if(marks>=75){
           ch='A';
           System.out.println("grade: "+ch);
        }
        else if(marks>=65){
            ch='B';
           System.out.println("grade: "+ch);
        }
        else if(marks>=55){
            ch='C';
           System.out.println("grade: "+ch);
        }
        else if(marks>=40){
            ch='C';
           System.out.println("grade: "+ch);
        }
        else{
            ch='F';
            System.out.println("grade: "+ch);
        }
    }
    void result(){
        if(marks>=40){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
    }

}
public class q1 {
    public static void main(String[] args){
        Student s1=new Student(10,60);
        Student s2=new Student(11,35);
        Student s3=new Student(12,80);
        s1.find_grade();
        s2.find_grade();
        s3.find_grade();
        s1.result();
        s2.result();
        s3.result();
        s1.display();
        s2.display();
        s3.display();
    }
}
