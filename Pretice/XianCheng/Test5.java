package Pretice.XianCheng;

public class Test5 {
    /**
     * new Thread(String name);
     * new Thread(Runnable runnable);
     * new Thread(Runnable runnable,String name);
     **/
    public static void main(String[] args) throws InterruptedException {
        Thread thread1 = new Thread(new MyTread1(), "第一条线程");
        thread1.start();
        Thread.sleep(1000L);//当前执行的线程休眠多少秒后在往下
        new Thread(()->{  for (int i = 0; i < 10; i++) {System.out.println(Thread.currentThread().getName()+":第"+i+"次执行");}},"第二条线程").start();
        Thread.sleep(1000L);
        thread1.setName("第一条线程的第二个名字");
        System.out.println(thread1.getName());
    }
}
class MyTread1 implements Runnable{

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName()+":第"+i+"次执行");
        }
    }
}
