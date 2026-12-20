
package Numbersums;

import java.util.*;

public class Happy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        while (n != 1 && n != 4) {

            int sum = 0;

            for (int i = n; i > 0; i = i / 10) {

                int digit = i % 10;

                sum = sum + digit * digit;
            }

            n = sum;
        }

        if (n == 1) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not Happy Number");
        }
    }
}
