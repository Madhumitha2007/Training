
package String;
import java.util.Scanner;

public class NonRepeatingChars {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String s = sc.nextLine();

        System.out.print("Non-repeating characters: ");
        s = s.toLowerCase();

        for (int i = 0; i < s.length(); i++) {

            int count = 0;

            for (int j = 0; j < s.length(); j++) {

                if (s.charAt(i) == s.charAt(j)) {
                    count++;
                }
            }

            if (count == 1 && s.charAt(i) != ' ') {
                System.out.print(s.charAt(i) + " ");
            }
        }

        sc.close();
    }
}
