import java.util.Scanner;
 
public class Main {
    public static void main(String args[]) {
        
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        for(int i=0;i<t;i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            
            int count = 0;
            
            for(int j=0;j<a;j++) {
                double v = sc.nextDouble();
                double f = sc.nextDouble();
                double c = sc.nextDouble();
                double total = v*(f/c);
                if(total-b>=0) {
                    count += 1;
                }
            }
            System.out.println(count);
        }
    }
}