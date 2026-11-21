import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        if(K==0) System.out.print(0);
        else System.out.print(N*(K-1)+1);
    }
}