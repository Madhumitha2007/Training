
package Numbersums;

import java.util.*;

public class Adams {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int square = n * n;
        int rev = 0;

        for (int i = n; i > 0; i = i / 10) {
            int digit = i % 10;
            rev = rev * 10 + digit;
        }

        int sq = rev * rev;
        int rev2 = 0;

        for (int i = sq; i > 0; i = i / 10) {
            int digit = i % 10;
            rev2 = rev2 * 10 + digit;
        }

        if (square == rev2) {
            System.out.println("Adam Number");
        } else {
            System.out.println("Not Adam Number");
        }
    }
}
