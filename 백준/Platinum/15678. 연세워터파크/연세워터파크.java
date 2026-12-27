import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) arr[i] = sc.nextInt();
        PriorityQueue<long[]> pq = new PriorityQueue<>(
                (a, b) -> Long.compare(b[0], a[0])
        );
        long max = Long.MIN_VALUE;

        long dp[] = new long[n];
        for(int i = 0;i<n;i++){
            if(pq.isEmpty()){
                dp[i] = arr[i];
                pq.add(new long[]{dp[i],i});
            }
            else{
                long st = arr[i];
                while(!pq.isEmpty()){
                    long[] c = pq.poll();
                    if(i-c[1]>d) continue;
                    else{
                        st = Math.max(c[0],0)+arr[i];
                        pq.add(c);
                    }
                    break;
                }
                dp[i] = st;
                pq.add(new long[]{st,i});
            }
            max =  Math.max(max,dp[i]);
        }
        System.out.print(max);
    }
}