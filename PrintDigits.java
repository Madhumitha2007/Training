
package Numbersums;

import java.util.*;

public class PrintDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int rev = 0;

        for (int i = n; i > 0; i = i / 10) {
            int digit = i % 10;
            rev = rev * 10 + digit;
        }

        for (int i = rev; i > 0; i = i / 10) {
            int digit = i % 10;
            System.out.print(digit + " ");
        }
    }
}
