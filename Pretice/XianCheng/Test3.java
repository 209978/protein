package Pretice.XianCheng;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class Test3 {
    /**
     * 前面两种方法里面的run方法没有返回类型,而且出错没法抛出去，只能捕获
     * 1.创建任务类实现Callable接口 class MyCallable implements Callable<  >  这个< >里面放的是泛型 表示返回的类型
     * 2.创建任务类对象
     * 3.定义桥梁
     * 4.创建线程对象
     * 5.开启线程
     * @param args
     */
//    Thread 只认识 Runnable，不认识 Callable！
//    底层关系
//    Callable：有返回值、能抛出异常的任务接口，但是！Thread 的构造方法不能直接接收 Callable
//    Thread 只能接收：Runnable
//    FutureTask implements Runnable
//    同时内部包装了 Callable
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        MyCallable myCallable=new MyCallable();
        FutureTask<String> task=new FutureTask<>(myCallable);
        Thread thread=new Thread(task);
        thread.start();
        System.out.println(task.get());
        for (int i = 0; i < 10; i++) {
            System.out.println("main:"+i);
        }
        System.out.println(task.get());//这个玩意有阻塞,要求把线程执行完了才往下走
    }
}
class MyCallable implements Callable<String>{

    @Override
    public String call() throws Exception {
        for (int i = 0; i < 10; i++) {
            System.out.println("线程:"+i);
        }
        return "我爱打游戏";
    }
}
