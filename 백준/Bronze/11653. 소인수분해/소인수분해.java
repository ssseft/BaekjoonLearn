import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        if(n==1) return;
        for(int i = 2;i<=n;i++){
            if(n%i==0) {
                sb.append(i + "\n");
                n/=i--;
            };
            if(n==1) break;
        }
        System.out.print(sb.toString().trim());
    }
}