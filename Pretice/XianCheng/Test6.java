package Pretice.XianCheng;


public class Test6 {
    public static boolean hasProduce=false;
    public synchronized  void produde() throws InterruptedException {
        while (hasProduce){
            wait();
        }
        System.out.println("生成了一件商品");
        hasProduce=true;
        notify();
    }
    public synchronized void consumer() throws InterruptedException {
        while (!hasProduce){//为什么不用if因为要等到补货完再往下走，就用if的话判断一次，那还没生产
            wait();
        }
        System.out.println("买到了一件商品");
        hasProduce=false;
        notify();
    }
    public static void main(String[] args) {
        Test6 test6demo=new Test6();
        new Thread(()->{
            for (int i = 0; i < 5; i++) {
                try {
                    test6demo.produde();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },"生成者").start();
        new Thread(()->{
            for (int i = 0; i < 5; i++) {
                try {
                    test6demo.consumer();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },"消费者").start();
    }
}

