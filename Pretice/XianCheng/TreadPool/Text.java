package Pretice.XianCheng.TreadPool;

import java.util.concurrent.*;

public class Text {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThreadPoolExecutor pool=new ThreadPoolExecutor(
                3,10,60, TimeUnit.SECONDS,new ArrayBlockingQueue<>(20), Executors.defaultThreadFactory(),new ThreadPoolExecutor.AbortPolicy()
        );
        Future<String> future=pool.submit(()->{return "我爱打游戏";});
        System.out.println(future.get());
    }
}
