package Pretice.LambdaTest;

public class Test2 {
    public static void main(String[] args) {
        //匿名内部类
        useInterA(new InterA() {
            @Override
            public void show(int a, int b) {
                System.out.println(a+b);
            }
        });
        System.out.println("--------------------Lambda表达式");
        useInterA((int a,int b)->{System.out.println(a+b);});
    }
    public static void useInterA(InterA interA){
        interA.show(10,1);
    }
}
@FunctionalInterface
interface InterA{
    public abstract void show(int a,int b);
}
