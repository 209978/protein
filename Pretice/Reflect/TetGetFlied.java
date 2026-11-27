package Pretice.Reflect;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TetGetFlied {
    public static void main(String[] args) throws NoSuchFieldException {
        Class c=Cat.class;
        Field[] files=c.getFields();//获取所有public类
        for (Field file:files){
            System.out.println(file);
        }
        Field field=c.getField("a");//获得某个变量对象,Field getField（Starting name）(里面是变量的名字)
        System.out.println(field);
        System.out.println("-------------------");
        Field[] fields=c.getDeclaredFields();//获取所有变量
        for (Field field1:fields) {
            System.out.println(field1);
        }
        System.out.println("-------------------");
        Field field1=c.getDeclaredField("name");
        System.out.println(field1);
    }
    @Test
    public void Test() throws Exception{
        //赋值 Filed提供方法
        /*
        void set(Object obj,Object value)
        Object get (Object obj)
        public void setAccessible
         */
        Class c= Cat.class;
        Field field=c.getDeclaredField("age");
        field.setAccessible(true);//private 要解除限制
        Constructor constructor=c.getDeclaredConstructor(String.class,int.class);
        constructor.setAccessible(true);
        Cat cat=(Cat) constructor.newInstance("雪球",3);
        System.out.println(cat);
        field.set(cat,1);
        System.out.println(cat);
        System.out.println((int) field.get(cat));
    }
    @Test
    public void TestGetMenthom() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class c= Cat.class;
        Constructor constructor=c.getDeclaredConstructor(String.class,int.class);
        constructor.setAccessible(true);
        Cat cat=(Cat) constructor.newInstance("小猫",5);
        //获取Method对象
        Method[] methods= c.getMethods();//会获得所有的方法 包括Object里面的方法
        for (Method method:methods){
            System.out.println(method);
        }
        System.out.println("-----------------");
        //执行方法
        //public Object invoke(Object obj，Object...)触发某个对象的该方法执行
        //普通方法无参的getMethod（）里面只用写方法名 invoke（）里面只用写个对象
        //有参的第一个写方法名，剩下的写参数的.class
        //静态的invoke(null)
        //返回的对象是Objece类的要强转
        Method method= c.getMethod("getName");
        String result=(String) method.invoke(cat);
        System.out.println(result);
        System.out.println("-----------------------");
        Method method1=c.getDeclaredMethod("eat", String.class);
        method1.setAccessible(true);
        String s=(String) method1.invoke(cat,"猫粮");
        System.out.println(s);
    }
}

