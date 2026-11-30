package Main.collections;

import java.util.ArrayList;
import java.util.Collection;

public class genrics {
    int a = 10;
    Integer b = a ;
    Integer c = Integer.valueOf(a);
    public static class  A<T extends Number , B extends String >    {
        T a ;
        Integer b ;
        A(T a, Integer b){
            this.a = a;
            this.b = b;
            System.out.println("1st called");
        }
        A(T a, String b){
            this.a = a;
            this.b = Integer.valueOf(b);
            System.out.println("2nd called");
        }
        double result(){
            return a.doubleValue() + b.doubleValue();
        }
    }

     public static void main() {
    A<Integer,String> a = new A<Integer, String>(2,"2");
        System.out.println(a.result());
    }



}
