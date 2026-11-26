import java.util.Scanner;
 
public class Main {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 입력 받은 숫자를 변수에 저장
        String input = sc.next();
        
        // 입력된 숫자가 유진수인지 판별하여 결과 출력
        if (isEugeneNumber(input)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
    
   
    public static boolean isEugeneNumber(String num) {
        int len = num.length();
      
        for (int i = 1; i < len; i++) {
           
            String firstPart = num.substring(0, i);
            String secondPart = num.substring(i);
            
            if (calculateProduct(firstPart) == calculateProduct(secondPart)) {
                return true;
            }
        }
        return false;
    }
    public static long calculateProduct(String num) {
        long product = 1;
        for (int i = 0; i < num.length(); i++) {
            int digit = Character.getNumericValue(num.charAt(i));
            product *= digit;
        }
        return product;
    }
    
}