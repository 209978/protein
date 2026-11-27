package Pretice.Unkonw;

import java.util.Scanner;

public class Text_17___random {
    public static void main(String[] args) {
        int min=1;
        int max=100;
        int count=1;
        int randomNum=min+(int)(Math.random()*(max-min+1));
        System.out.print("请猜猜这个数是多少？");
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        while(a!=randomNum){
            if(a>randomNum){
                System.out.println("数大了，再菜");
            }else{
                System.out.println("数小了，再菜");
            }
            count++;
            a=in.nextInt();
        }
        System.out.println("您猜对了，数是"+randomNum+"您一共猜了"+count+"次");
        in.close();
    }
}
