package String;
import java.util.Scanner;

public class ReplaceWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sentence:");
        String str = sc.nextLine();

        System.out.println("Enter word to replace:");
        String oldword = sc.next();

        System.out.println("Enter new word:");
        String newword = sc.next();

        String result = str.replace(oldword, newword);
        System.out.println("Output: " + result);
        sc.close();
    }
}
