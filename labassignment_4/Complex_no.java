package labassignment_4;
class complex{
    int real;
    int imag;
    complex(int real,int imag){
        this.real=real;
        this.imag=imag;
    }
    complex add(complex c){
        complex r=new complex(real+c.real,imag+c.imag);
        return r;
    }
    complex sub(complex c){
        complex r=new complex(real-c.real,imag-c.imag);
        return r;
    }
    void display(){
        System.out.println(real+","+imag+"i");
    }
}
public class Complex_no {
    public static void main(String[] args){
        complex c1=new complex(3,4);
        complex c2=new complex(2,8);
        complex c3=c1.add(c2);
        c3.display();
        complex c4=new complex(3,4);
        complex c5=new complex(2,8);
        complex c6=c4.sub(c5);
        c6.display();

        
    }
}
