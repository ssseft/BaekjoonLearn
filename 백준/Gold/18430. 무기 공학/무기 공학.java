import java.util.*;

public class Main{
    static int max = 0;
    static int cnt = 0;
    static int[] dx = {1,-1,-1,1};
    static int[] dy = {-1,-1,1,1};
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++) arr[i][j] = sc.nextInt();
        }

        recursion(arr,0);
        System.out.println(max);
    }
    static void recursion(int[][] arr, int idx) {
        max = Math.max(cnt, max);
        for (int i = idx; i < arr.length * arr[0].length; i++) {
            int x = i/arr[0].length;
            int y = i%arr[0].length;
            if (arr[x][y] == 0) continue;
            for(int k=0;k<4;k++){
                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx<0||ny<0||nx>=arr.length||ny>=arr[0].length) continue;
                if (arr[nx][y]==0||arr[x][ny]==0) continue;

                int a = arr[x][y];
                int b = arr[nx][y];
                int c = arr[x][ny];
                int score = 2*a+b+c;

                cnt += score;
                arr[x][y] = 0;
                arr[nx][y] = 0;
                arr[x][ny] = 0;
                recursion(arr,i+1);
                cnt -= score;
                arr[x][y] = a;
                arr[nx][y] = b;
                arr[x][ny] = c;
            }
        }
    }
}