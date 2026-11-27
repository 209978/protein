package Pretice.Unkonw;

import java.util.Scanner;

public class Huiwen1 {
    public static void main(String[] args) {
        System.out.println("请输入字符串");
        Scanner in=new Scanner(System.in);
        String str=in.next();
        if(str.length()==0){
            System.out.println("空的");
            return;
        }
        int i;
        int j;
        int start=0;
        int max=1;
        for(i=0;i<str.length();i++){
            int l1=i;
            int r1=i;
            while (l1>=0 && r1<str.length() && str.charAt(l1)==str.charAt(r1)){
                int len1=r1-l1+1;
                if(len1>max){
                    start=l1;
                    max=len1;
                }
                l1--;
                r1++;
            }
        }
        for(i=0;i<str.length();i++){
            int l2=i;
            int r2=i+1;
            while(l2>=0 && r2<str.length() && str.charAt(l2)==str.charAt(r2)){
            int len2=r2-l2+1;
            if(len2>max){
                    start=l2;
                    max=len2;
                }

                l2--;
                r2++;
            }
        }
        System.out.print("最长的回文字符串：");
        System.out.println(str.substring(start,start+max));
    }
}
