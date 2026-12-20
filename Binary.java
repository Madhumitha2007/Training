
package Numbersums;

import java.util.*;

public class Binary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int rev = 0;
        int place = 1;

        for (int i = n; i > 0; i = i / 2) {

            int rem = i % 2;

            rev = rev + rem * place;

            place = place * 10;
        }

        System.out.println(rev);
    }
}
