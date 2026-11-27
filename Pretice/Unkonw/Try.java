package Pretice.Unkonw;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Try {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //输入整数;
        boolean exist=false;
        while (!exist) {
            try {
                System.out.println("请输入一个整数：");
                int sum = sc.nextInt();
                System.out.println("您输入的整数是" + sum);
                exist=true;
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("输入的类型不匹配，请重新输入");
                sc.next();
            }
        }
        exist=false;
        //字符串转int
        while (!exist){
            try {
                String str=sc.nextLine();
                int numInt=Integer.parseInt(str);
                System.out.println("字符串转int:"+numInt);
                exist=true;
            }catch (NumberFormatException e){
                System.out.println("输入错误，重新输入");
            }
        }
        //字符串转double
        exist=false;
        while(!exist){
            try{
                String str1=sc.nextLine();
                double numDouble=Double.parseDouble(str1);
                System.out.println("字符串转double:"+numDouble);
                exist=true;
            }catch (NumberFormatException e){
                System.out.println("double类型不匹配");
            }
        }
        //字符串转float
        exist=false;
        while(!exist){
            try{
                String str2=sc.nextLine();
                float numFloat=Float.parseFloat(str2);
                System.out.println("字符串转float："+numFloat);
                exist=true;
            }catch (NumberFormatException e){
                System.out.println("float类型不匹配");
            }
        }
    }
}
