package Pretice.Unkonw;

import java.util.Scanner;

public class QianZhuiHeTwo {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int m=in.nextInt();
        int n=in.nextInt();
        int[][] arr=new int[m][n];
        int i;
        int j;
        for (i = 0; i <m ; i++) {
            for (j=0;j<n;j++){
                arr[i][j]=in.nextInt();
            }
        }
        int [][]dp=new int[m+1][n+1];
        for ( i = 1; i <=m ; i++) {
            for (j=1;j<=n;j++){
                dp[i][j]=arr[i-1][j-1]+dp[i][j-1]+dp[i-1][j]-dp[i-1][j-1];
            }
        }
        //或者先算每一行的前缀和，再算没一列的前缀和;
//        for ( i = 1; i <=m ; i++) {
//            for (j=1;j<=n;j++){
//                dp[i][j]=arr[i-1][j-1]+dp[i][j-1];
//            }
//        }
//        for (j=1;j<=n;j++){
//            for (i=1;i<=m;i++){
//                dp[i][j]+=dp[i-1][j];
//            }
//        }
        int x1=in.nextInt();
        int y1=in.nextInt();
        int x2=in.nextInt();
        int y2=in.nextInt();
        int sum = dp[x2][y2] - dp[x2][y1-1] - dp[x1-1][y2] + dp[x1-1][y1-1];
        System.out.println(sum);
    }
}
