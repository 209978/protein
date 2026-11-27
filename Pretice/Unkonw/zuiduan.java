package Pretice.Unkonw;

import java.util.Scanner;

public class zuiduan {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int m=in.nextInt();
        int n=in.nextInt();
        int [][]arr=new int[m][n];
        int i;
        int j;
        for(i=0;i<arr.length;i++){
            for(j=0;j<arr[i].length;j++){
                arr[i][j]=in.nextInt();
            }
        }
        int [][]dp=new int[m][n];
        dp[0][0]=arr[0][0];
        //初始化第一行，只能从左往右
        for(i=1;i<n;i++){
            dp[0][i]=dp[0][i-1]+arr[0][i];
        }
        //初始化第一列，只能从上往下
        for(i=1;i<m;i++){
            dp[i][0]=dp[i-1][0]+arr[i][0];
        }
        for(i=1;i<m;i++){
            for(j=1;j<n;j++){
                //取上方和左方的最小值加上arr[i][j]
                dp[i][j]=Math.min(dp[i-1][j],dp[i][j-1])+arr[i][j];
            }
        }
        System.out.println(dp[m-1][n-1]);
    }
}
