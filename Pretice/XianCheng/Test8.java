package Pretice.XianCheng;

public class Test8 {
    public static void main(String[] args) {
        Table table = new Table();
        new Thread(() -> {
            try {
                table.put();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "厨师A").start();
        new Thread(() -> {
            try {
                table.put();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "厨师B").start();
        new Thread(() -> {
            try {
                table.put();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "厨师A").start();
        new Thread(() -> {
            try {
                table.out();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "吃货A").start();
        new Thread(() -> {
            try {
                table.out();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "吃货B").start();
    }
}

class Table {
    private static boolean is = true;
    private final Object OBJ = new Object();

    public void put() throws InterruptedException {
        while (true) {
            synchronized (OBJ) {
//                if (is) {
//                    OBJ.wait();
//                } else {
//                    System.out.println(Thread.currentThread().getName() + "做了一个包子");
//                    is = true;
//                    OBJ.notifyAll();
//                }
                while (is) {
                    OBJ.wait();
                }
                System.out.println(Thread.currentThread().getName() + "做了一个包子");
                is = true;
                OBJ.notifyAll();
            }
        }
    }

    public void out() throws InterruptedException {
        while (true) {
            synchronized (OBJ) {
//                if (is) {
//                    System.out.println(Thread.currentThread().getName() + "吃了一个包子");
//                    is = false;
//                    OBJ.notifyAll();
//                } else {
//                    OBJ.wait();
//                }
                while (is) {
                    System.out.println(Thread.currentThread().getName() + "吃了一个包子");
                    is = false;
                    OBJ.notifyAll();
                }
                OBJ.wait();
            }
        }
    }
}
