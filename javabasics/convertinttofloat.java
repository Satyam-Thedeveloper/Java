package javabasics;

public class convertinttofloat {
    public static void main(String[] args) {
        int a=5;
        int x=2;
        //short s=3;
        float k=1.25f;
        //long l=s;
       // byte b=10;
        float f=(float)a/x;
        float c =a;
        long l=1000;
        short st=(short)l;
        double d=1.254d;
        float m=(float)d;
        short s=10;
        byte b=(byte)s;
        float x1=12345678.12f;
        int xy=(int)x1;
        System.out.println(c);
        System.out.println(d);
        System.out.println(f);
        //System.out.println(l);
        System.out.println(k);
        System.out.println(m);
        System.out.println(st);
        System.out.println("size of int :"+Byte.SIZE/8+" bytes");
        System.out.println("size of short :"+Short.SIZE/8+" bytes");
        System.out.println("size of int :"+Integer.SIZE/8+" bytes");
        System.out.println("size of long :"+Long.SIZE/8+" bytes");
        System.out.println("size of float :"+Float.SIZE/8+" bytes");
        System.out.println(b);
        System.out.println(x1);
        System.out.println(Float.MAX_VALUE);



    }
}
