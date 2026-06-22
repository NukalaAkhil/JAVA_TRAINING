package AdvanceJava.Generics;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        content<String> c= new content<>();
        content<Integer>c1=new content<>();
        c1.setName(2);
        System.out.println(c1.getName());
        c.setName("abc");
        System.out.println(c.getName());

        items<String,Double,Boolean> i=new items("Banana",10.3,true);
        System.out.println(i.getName()+ " "+ i.getB()+ " "+i.getD());

    }
}
