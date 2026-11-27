package Pretice.Unkonw;

import java.util.Scanner;

public class Huiwen2 {
    public static void main(String[] args) {
        System.out.println("请输入字符串");
        Scanner in =new Scanner(System.in);
        String str=in.next();
        int n=str.length();
        if(n==0){
            System.out.println("输入的是空字符串");
            return;
        }
        boolean [][]dp=new boolean[n][n];
        int i;
        int j;
        int max=1;
        int start=0;
        for(i=0;i<n;i++){
            dp[i][i]=true;
        }
        for(i=0;i<n-1;i++){
            j=i+1;
            if(str.charAt(i)==str.charAt(j)){
                dp[i][j]=true;
            }
            if(2>max){
                max=2;
                start=i;
            }
        }
        for(int L=3;L<=n;L++){
            for(i=0;i+L-1<n;i++){
                j=i+L-1;
                if(str.charAt(i)==str.charAt(j) && dp[i+1][j-1]==true){
                    dp[i][j]=true;
                    if(L>max){
                        max=L;
                        start=i;
                    }
                }
            }
        }
        System.out.print("最长的子回文字符为：");
        System.out.println(str.substring(start,start+max));
    }
}
