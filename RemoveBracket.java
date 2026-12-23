package String;
import java.util.*;
import java.util.regex.*;
public class RemoveBracket {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String s = sc.nextLine();
		String result = s.replaceAll("[(){}\\[\\]]","");
		System.out.println(result);
	}

}
