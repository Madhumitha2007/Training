
package Numbersums;

import java.util.*;

public class PhoneNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        long first = n / 10000000;
        long middle = (n / 10000) % 1000;
        long last = n % 10000;

        System.out.println(first + "-" + middle + "-" + last);
    }
}
