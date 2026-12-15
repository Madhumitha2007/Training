package myprogram;
import java.util.Scanner;

public class date {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String date = s.next(); 
        String[] parts = date.split("/");

        if (parts.length != 3) {
            System.out.println("Invalid Date");
        } else {
            int day = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int year = Integer.parseInt(parts[2]);

            boolean isValid = false;

            if (year >= 1 && month >= 1 && month <= 12) {
                int maxDays = 31;

                
                if (month == 4 || month == 6 || month == 9 || month == 11) {
                    maxDays = 30;
                } 
                
                else if (month == 2) {
                    if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                        maxDays = 29;
                    } else {
                        maxDays = 28;
                    }
                }

                if (day >= 1 && day <= maxDays) {
                    isValid = true;
                }
            }

            if (isValid) {
                System.out.println("Valid Date");
            } else {
                System.out.println("Invalid Date");
            }
        }

        s.close();
    }
}
