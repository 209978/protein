package Pretice.XianCheng;

public class Test4 {
    public static void main(String[] args) {
        Account account=new Account("银行卡",10000);
        new Thread(new AccountManger(account),"小明").start();
        new Thread(new AccountManger(account),"小红").start();
    }
}
class Account{
    private String id;
    private double balance;
    private final Object OBJ=new Object();
    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public Account() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
//    public  void drowmoney(double money){
//        String name=Thread.currentThread().getName();
//        synchronized (OBJ) {
//            if (money<=this.balance){
//                this.balance-=money;
//                System.out.println(name+"成功取走了"+money+"元");
//                System.out.println("还剩"+this.balance+"元");
//            }else {
//                System.out.println("余额不足"+Thread.currentThread().getName()+"没取成功");
//            }
//        }
//    }
    public synchronized void drowmoney(double money) {
        String name = Thread.currentThread().getName();
        if (money <= this.balance) {
            this.balance -= money;
            System.out.println(name + "成功取走了" + money + "元");
            System.out.println("还剩" + this.balance + "元");
        } else {
            System.out.println("余额不足" + Thread.currentThread().getName() + "没取成功");
        }
    }

}
class AccountManger implements Runnable{
    private Account account;

    public AccountManger(Account account) {
        this.account = account;
    }

    @Override
    public void run() {
        account.drowmoney(10000);
    }
}
