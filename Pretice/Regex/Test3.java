package Pretice.Regex;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        System.out.println("请输入邮箱");
        Scanner in=new Scanner(System.in);
        while (true) {
            String s=in.next();
            if (s.matches("\\w{2,}@\\w{2,20}(\\.\\w{2,10}){1,2}")){
                System.out.println("合规");
                break;
            }else {
                System.out.println("不合规");
            }
        }
    }
}
