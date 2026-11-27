package Pretice.LambdaTest;

import java.util.ArrayList;
import java.util.List;

public class Test3 {
    public static void main(String[] args) {
        Calculate add=(a,b)->a+b;
        Calculate sub=(a,b)->a/b;
        Calculate mul=(a,b)->a*b;
        int a=add.calculate(1,2);
        int b=sub.calculate(2,2);
        int c= mul.calculate(3,6);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println("---------------------");
        System.out.println("---------------------");
        List<String>list=new ArrayList<>();
        list.add("王肖然");
        list.add("贾哲");
        list.add("毛小草");
        list.forEach(name-> System.out.println(name));
        System.out.println("-------------------");
        list.forEach(System.out::println);
    }
}
interface Calculate{
    public abstract int  calculate(int a,int b);
}