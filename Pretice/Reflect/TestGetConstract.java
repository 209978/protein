package Pretice.Reflect;

import java.lang.reflect.Constructor;

public class TestGetConstract {
    public static void main(String[] args) throws NoSuchMethodException {
        //第一步先获取字节码对象
        Class c= Cat.class;
        //第二部获取类的全构造器
        Constructor[] constructor1=c.getConstructors();//这个方法只能获取public的
        for (Constructor constructor:constructor1){
            System.out.println(constructor);
        }
        System.out.println("获得某个public构造方法");
        Constructor s=c.getConstructor();//Constructor s=c.getConstructor()这个里面是>=0个参数，对应Cat类的构造方法
        System.out.println(s);
        System.out.println("--------------------------");
        Constructor[] constructor2=c.getDeclaredConstructors();//获取所有的构造器包括public  private
        for (Constructor constructor:constructor2){
            System.out.println(constructor);
        }
        System.out.println("获得某个任意构造方法");
        Constructor ss=c.getDeclaredConstructor();
        System.out.println(ss);
    }
}
