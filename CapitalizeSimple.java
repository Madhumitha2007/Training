package String;
import java.util.Scanner;

public class CapitalizeSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] c = s.toCharArray();

        for (int i = 0; i < c.length; i++) {
            // Capitalize if it is the start, end, or right next to a space
            if (i == 0 || i == c.length - 1 || c[i - 1] == ' ' || c[i + 1] == ' ') {
                c[i] = Character.toUpperCase(c[i]);
            }
        }

        System.out.println(c);
    }
}
