package Pretice.JiHe.Test1;


import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        StudenManger studentManger=new StudenManger();
        Scanner in=new Scanner(System.in);
        while (true){
            System.out.println("菜单：");
            StudenManger.show();
            System.out.println("-----------");
            System.out.println("请输入要做的项目");
            int x=in.nextInt();
            studentManger.Caozuo(x);
        }
    }
}
