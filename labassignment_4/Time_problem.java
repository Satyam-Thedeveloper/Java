package labassignment_4;
class time{
    int hr;
    int min;
    int sec;
    time(){
        hr=0;
        min=0;
        sec=0;
    }
    time(int hr,int min,int sec){
        this.hr=hr;
        this.min=min;
        this.sec=sec;
    }
    time add(time t){
        time a=new time(hr+t.hr+(min+t.min+(sec+t.sec)/60)/60,(min+t.min+(sec+t.sec)/60)%60,(sec+t.sec)%60);
        return a;
    }
    void display(){
        System.out.println(hr+" : "+min+" : "+sec);
    }
}
public class Time_problem {
    public static void main(String[] args){
       time t1=new time(2,45,50);
       time t2=new time(1,30,25);
       time t3=t1.add(t2);
       t3.display();
       
       
    }
}
