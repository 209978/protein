package Pretice.XianCheng;

public class Test1 {
    /**
     * 1.定义一个子类继承Tread并重写run方法
     * 2.创建建对象
     * 3.用对象调用start()方法    如果调用run方法那跟普通的类一样，就有个线程
     * 执行逻辑是main往下走,创建线程后分开，main继续走，线程走自己的，执行谁的看谁抢到了cpu
     * 缺点 类继承了Tread没办法继承其他类了
     * @param args
     */


    public static void main(String[] args) {
        MyTread myTread=new MyTread();
//        for (int i = 0; i < 10; i++) {
//            System.out.println("main:"+i);
//        }
        myTread.start();//必须要先执行线程的start()方法，不然不还是就一条线
        for (int i = 0; i < 10; i++) {
            System.out.println("main:"+i);
        }
    }
}
class MyTread extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("线程:"+i);
        }
    }
}
