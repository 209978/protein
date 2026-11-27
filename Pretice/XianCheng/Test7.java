package Pretice.XianCheng;

public class Test7 {
    private static boolean is=true;
    private static final Object obj=new Object();
    public static void main(String[] args) {
        new Thread(()->{
            while (true){
                synchronized (obj) {
                    if (!is){
                        System.out.println("生产了一个商品");
                        is=true;
                        obj.notify();
                        }else {
                        try {
                            obj.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                }
            }
        }).start();
        new Thread(()->{
            while (true){
                synchronized (obj) {
                    if (is){
                        System.out.println("买到了一个商品");
                        is=false;
                        obj.notify();
                    }else {
                        try {
                            obj.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }).start();
    }
}
