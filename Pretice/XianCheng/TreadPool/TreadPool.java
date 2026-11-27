package Pretice.XianCheng.TreadPool;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class TreadPool {
    /**
     * 自定义线程池
     * 1.核心线程数  正式工
     * 2.最大容量    正式工加临时工
     * 3.临时工存在的时间
     * 4.临时工存在的时间单位
     * 5.线程池可以执行的最大任务量
     * 6.创建线程的方法
     * 7.这么处理多余线程
     * 如果要是任务大于最大容量+客房量会报错
     * @param args
     */
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThreadPoolExecutor pool=new ThreadPoolExecutor(
                3,10,60, TimeUnit.SECONDS,new ArrayBlockingQueue<>(20), Executors.defaultThreadFactory(),new ThreadPoolExecutor.AbortPolicy()
        );
        //把Callable 交给线程处理
        //Future拿到执行的结果
        //Future<Integer> future=pool.submit(new Calc(100));
        //Future<String> future= pool.submit(()->{return "我爱打游戏";});
        //System.out.println(future.get());
        List<Future<Integer>> list=new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Future<Integer> future=pool.submit(new Calc(i));
            list.add(future);
            System.out.println("main提交任务："+i);
        }
        for (Future future: list){
            System.out.println(future.get());
        }
    }
}
class Calc implements Callable<Integer>{
    private int n=0;

    public Calc(int n) {
        this.n = n;
    }

    @Override
    public Integer call() throws Exception {
        Thread.sleep(1000);
        System.out.println(Thread.currentThread().getName()+"正在执行任务"+n);
        return n;
    }
}