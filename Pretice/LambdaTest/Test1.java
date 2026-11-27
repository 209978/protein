package Pretice.LambdaTest;

public class Test1 {
    public static void main(String[] args) {
        Animal cat=new Animal() {
            @Override
            public void show() {
                System.out.println("喵喵喵喵喵");
            }
        };
        cat.show();
        Animal dog=()->{System.out.println("汪汪汪汪");};
        dog.show();
        System.out.println("---------------");
        Animal cat2=()->{
            System.out.println("miao miao miao");
        };
        cat2.show();
        System.out.println("__________________");
        Greeting name1=(String name)->{System.out.println("我叫:"+name);};
        Greeting name2=(name)->{System.out.println("我叫:"+name);};
        name1.sayHello("王肖然");
        name2.sayHello("贾哲");
    }
}
@FunctionalInterface//只能有一个抽象方法
interface Animal{
    public abstract void show();
    public abstract String toString();
    //public abstract void show1();
}
@FunctionalInterface
interface Greeting{
    public abstract void sayHello(String name);
}

