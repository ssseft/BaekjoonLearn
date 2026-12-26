import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        long[] arr = new long[n];
        for(int i = 0; i < n; i++) arr[i] =  sc.nextInt();
        int[] prev = new int[n-1];
        int[] next = new int[n-1];
        PriorityQueue<long[]> pq = new PriorityQueue<>(
                (a, b) -> Long.compare(a[0], b[0])
        );
        for(int i = 1;i<n-1;i++) prev[i] = i-1;
        for(int i = 0;i<n-2;i++) next[i] = i+1;
        prev[0] = next[n-2] = -1;

        boolean[] use = new boolean[n-1];
        long[] dist = new long[n-1];
        for(int i = 0; i < n-1; i++){
            dist[i] = (long) arr[i+1] - arr[i];
            pq.add(new long[]{dist[i],i});
        }
        // 큐에서 꺼내고
        // 사용되었으면 continue
        // 누적 비용 계산
        // 양옆 인덱스 갱신 및 처리
        long ans = 0;

        while(k>0){
            long[] c =  pq.poll();
            int cnum = (int)c[1];
            if(use[cnum]) continue;

            ans += c[0];
            k--;
            if(prev[cnum]==-1){
                use[cnum] = true;
                if(next[cnum]!=-1) {
                    use[next[cnum]] = true;
                    if(next[next[cnum]]!=-1) prev[next[next[cnum]]] = -1;
                }
            }
            else if(next[cnum]==-1){
                use[cnum] = true;
                if(prev[cnum]!=-1) {
                    use[prev[cnum]] = true;
                    if(prev[prev[cnum]]!=-1) next[prev[prev[cnum]]] = -1;
                }
            }
            else{
                long cdist = dist[prev[cnum]]+dist[next[cnum]]-c[0];
                dist[cnum] = cdist;
                pq.add(new long[]{cdist,cnum});
                use[prev[cnum]] = true;
                use[next[cnum]] = true;

                prev[cnum] = prev[prev[cnum]];
                if(prev[cnum]!=-1) next[prev[cnum]] = cnum;

                next[cnum] = next[next[cnum]];
                if(next[cnum]!=-1) prev[next[cnum]] = cnum;
            }
        }

        System.out.print(ans);
    }
}