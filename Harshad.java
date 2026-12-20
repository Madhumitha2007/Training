
package Numbersums;

import java.util.*;

public class Harshad {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;

        for (int i = n; i > 0; i = i / 10) {

            int digit = i % 10;

            sum = sum + digit;
        }

        if (n % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not Harshad Number");
        }
    }
}
