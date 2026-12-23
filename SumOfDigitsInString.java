package String;
import  java.util.*;
import java.util.regex.*;
public class SumOfDigitsInString {
	public static void main(String[] args) {
		Scanner sc = new  Scanner(System.in);
		System.out.println("Enter a string with numbers:");
		String name  = sc.nextLine();
		int sum = 0;
		for(int i =0;i<name.length();i++) {
			char ch = name.charAt(i);
			if (Character.isDigit(ch)) {
				sum += Character.getNumericValue(ch);
			}
		}
		System.out.println(sum);
	}

}
