package String;
import java.util.Scanner;

public class NonRepeatingChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.nextLine();
        char[] c = s.toCharArray();

        System.out.print("Non-repeating : ");
        for (int i = 0; i < c.length; i++) {
            int count = 0;

           
            for (int j = 0; j < c.length; j++) {
                if (c[i] == c[j]) {
                    count++;
                }
            }

            
            if (count == 1 && c[i] != ' ') {
                System.out.print(c[i] + " ");
            }
        }
        sc.close();
    }
}
