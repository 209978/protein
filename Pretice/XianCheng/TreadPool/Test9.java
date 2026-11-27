package Pretice.XianCheng.TreadPool;

public class Test9 {
    public static void main(String[] args) {
        Ticket ticket=new Ticket();
        new Thread(ticket,"窗口一").start();
        new Thread(ticket,"窗口二").start();
        new Thread(ticket,"窗口三").start();
    }
}
class Ticket implements Runnable{
    private int count=100;
    private int number1=0;
    private int number2=0;
    private int number3=0;
    @Override
    public void run() {
        String name=Thread.currentThread().getName();
            while (true){
                try {
                    // ✅ 休眠，主动让出CPU，其他线程才有机会抢锁
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (Test9.class) {
                    if (count <= 0){
                        break;
                    }
                    if (name.equals("窗口一")) {
                        number1++;
                        System.out.println(name+"卖出了一张票");
                    } else if (name.equals("窗口二")){
                        number2++;
                        System.out.println(name+"卖出了一张票");
                    } else {
                        number3++;
                        System.out.println(name+"卖出了一张票");
                    }
                    count--;
                }
            }

        synchronized (Test9.class) {
            if (name.equals("窗口一")) {
                System.out.println(name+"卖出了"+number1+"张票");
                System.out.println("窗口二卖出了"+number2+"张票");
                System.out.println("窗口三卖出了"+number3+"张票");
            }
        }
    }
}
