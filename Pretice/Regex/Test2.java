package Pretice.Regex;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        System.out.println("请输入你的手机号");
        Scanner in=new Scanner(System.in);
        while (true) {
            String number=in.next();
            if (number.matches("(1[369]\\d{9})|(0\\d{2,7}-?[1-9]{4,19})")){
                System.out.println("符规则");
                break;
            }else {
                System.out.println("不符合规则");
            }
        }
    }
}
