
package Numbersums;

import java.util.*;

public class Strong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;

        for (int i = n; i > 0; i = i / 10) {

            int digit = i % 10;
            int fact = 1;

            for (int j = 1; j <= digit; j++) {
                fact = fact * j;
            }

            sum = sum + fact;
        }

        if (sum == n) {
            System.out.println("Strong Number");
        } else {
            System.out.println("Not Strong Number");
        }
    }
}
