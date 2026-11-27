package Pretice.XianCheng;

public class DeadLock {
    public static void main(String[] args) {
        String r="筷子左";
        String l="筷子右";
        new Thread(()->{
            while (true){
                synchronized (r){
                    System.out.println("小明拿到了筷子左，等待筷子右");
                    synchronized (l){
                        System.out.println("小明都拿到了，开吃");
                    }
                }
            }
        },"小明").start();
        new Thread(()->{
            while (true){
                synchronized (l){
                    System.out.println("小红拿到了筷子左，等待筷子右");
                    synchronized (r){
                        System.out.println("小红都拿到了，开吃");
                    }
                }
            }
        },"小红").start();
    }
}
