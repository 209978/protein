package Pretice.XianCheng;

public class Test2 {
    /**
     * 创建一个类使其实现Runnable
     * 1.创建类
     * 2.创建线程对象(有个构造方法把创建的类给这个线程对象)
     * 3.开启线程
     * 优点 可以实现其他接口 可以继承其他类
     * 缺点 要多个Runnable对象
     */


    //为什么会看见-------------出现的为=位置不对，是因为main往下走了，但是线程还没走完
    public static void main(String[] args) throws InterruptedException {
        MyRunable myRunable=new MyRunable();
        Thread thread=new Thread(myRunable);
        thread.start();
        for (int i = 0; i < 10; i++) {
            System.out.println("main:"+i);
        }
        //thread.join();
        System.out.println("------------------");
        System.out.println("------------------");
        System.out.println("------------------");
        Thread thread1=new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("线程:"+i);
                }
            }
        });
        thread1.start();
        for (int i = 0; i < 10; i++) {
            System.out.println("main:"+i);
        }
        //thread1.join();
        System.out.println("------------------");
        System.out.println("------------------");
        System.out.println("------------------");
        Thread thread2=new Thread(()->{ for (int i = 0; i < 10; i++) {System.out.println("线程:"+i);}});
        thread2.start();
        for (int i = 0; i < 10; i++) {
            System.out.println("main:"+i);
        }
        //thread2.join();
    }
}
class MyRunable implements Runnable{

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("线程:"+i);
        }
    }
}
