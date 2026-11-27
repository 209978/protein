package Pretice.Reflect;

import java.lang.reflect.Constructor;

public class TestUseGetCinstract {
    public static void main(String[] args) throws Exception {
        Class c= Cat.class;
        Constructor constructor= c.getConstructor();
        //创建对象
        Cat cat=(Cat) constructor.newInstance();//这个方法返回的是Object类会报错
        System.out.println(cat);
        System.out.println("---------------------------");
        Constructor constructor1=c.getDeclaredConstructor(String.class,int.class);
        //操作私有构造时要暴力反射
        constructor1.setAccessible(true);//如果没有这个会报错
        Cat cat1=(Cat) constructor1.newInstance("雪球",3);

        System.out.println(cat1);
    }
}
