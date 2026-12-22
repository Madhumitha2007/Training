package String;
import java.util.Scanner;

public class sumofdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String input = sc.nextLine();
        
        int sum = 0;
        char[] chars = input.toCharArray();

        for (char ch : chars) {
            
            if (ch >= '0' && ch <= '9') {
                
                sum += (ch - '0');
            }
        }

        System.out.println("Sum of digits: " + sum);
        sc.close();
    }
}
