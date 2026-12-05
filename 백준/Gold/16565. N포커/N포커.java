import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long[][] dp = new long[14][53];
        long[][] pascal = new long[53][53];
        pascal[0][0] = 1;
        pascal[0][1] = 1;
        pascal[1][1] = 1;
        pascal[0][2] = 1;
        pascal[1][2] = 2;
        pascal[2][2] = 1;

        for(int i = 0;i<53;i++){
            for(int j = 3;j<53;j++){
                if(i>j) continue;
                if(i==0||i==j) {
                    pascal[i][j] = 1;
                    continue;
                }
                pascal[i][j] = (pascal[i-1][j-1]  + pascal[i][j-1])%10007;
            }
        }


        dp[0][0] = 1;
        for(int i = 1;i<14;i++){
            for(int j = 0;j<53;j++){
                long sum = 0;
                for(int k = 0;k<4;k++){
                    if(j-k>=0){
                        sum += dp[i-1][j-k] * cal(k);
                    }
                }
                sum %=10007;
                dp[i][j] = sum;
            }
        }

        System.out.print((pascal[n][52]-dp[13][n]+10007)%10007);


    }
    static int cal(int a){
        if(a==0) return 1;
        if(a==1) return 4;
        if(a==2) return 6;
        else return 4;
    }
}