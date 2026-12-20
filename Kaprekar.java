
package Numbersums;

import java.util.*;

public class Kaprekar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int square = n * n;
        int count = 0;

        for (int i = n; i > 0; i = i / 10) {
            count++;
        }

        int divisor = 1;

        for (int i = 1; i <= count; i++) {
            divisor = divisor * 10;
        }

        int right = square % divisor;
        int left = square / divisor;

        if (left + right == n) {
            System.out.println("Kaprekar Number");
        } else {
            System.out.println("Not Kaprekar Number");
        }
    }
}
