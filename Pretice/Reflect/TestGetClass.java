package Pretice.Reflect;

public class TestGetClass {
    //获取字节码对象的三种方法
    public static void main(String[] args) throws ClassNotFoundException {
        //1.
        Class c1=Cat.class;
        //2
        Class c2=Class.forName("Pretice.Reflect.Cat");
        //3
        Cat cat=new Cat();
        Class c3=cat.getClass();
        System.out.println(c1==c2);
        System.out.println(c2==c3);
    }
}
