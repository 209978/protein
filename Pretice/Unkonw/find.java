package Pretice.Unkonw;

import java.util.Scanner;

public class find {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("请输入两个字符串");
        String s1=in.nextLine();
        String s2=in.nextLine();
        in.close();
        int count=0;
        int len=0;
        if(s2.length()==0 ||s1.length()<s2.length()){
            System.out.println("输入错误");
            return;
        }
        for(int i=0;i<=s1.length()-s2.length();i++){
            int j=0;
            while(j<s2.length() && s1.charAt(i+j)==s2.charAt(j)){
                    j++;
            }
            if(j==s2.length()){
                count++;
                System.out.println("第"+count+"次出现是起始位置是"+i);
            }
        }
    }
}
