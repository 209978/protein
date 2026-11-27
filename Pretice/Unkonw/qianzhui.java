package Pretice.Unkonw;

import java.util.Scanner;

public class qianzhui {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int len=in.nextInt();

        int[] arr=new int[len];
        int i;
        for(i=0;i<=len;i++)
        {
            arr[i]=in.nextInt();
        }
        int[] dp=new int[len+1];
        dp[0]=0;
        for(i=1;i<len;i++) {
            dp[i] = dp[i - 1] + arr[i - 1];
        }
        int count=in.nextInt();
        for(i=0;i<count;i++)
        {
            int l=in.nextInt();
            int r=in.nextInt();
            int result=dp[r]-dp[l-1];
            System.out.println(result);
        }
    }
}
