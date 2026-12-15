package myprogram;
import java.util.Scanner;

public class time {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] parts = s.next().split(":");

        if (parts.length != 2) {
            System.out.println("Invalid Time");
        } else {
            int hh = Integer.parseInt(parts[0]);
            int mm = Integer.parseInt(parts[1]);

            if (hh >= 0 && hh <= 23 && mm >= 0 && mm <= 59) {
                System.out.println("Valid Time");
            } else {
                System.out.println("Invalid Time");
            }
        }

        s.close();
    }
}

