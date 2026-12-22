package String;
import java.util.*;
import java.util.regex.*;
public class toggle {
	public static void main(String[] args) {
		String result ="";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string:");
		String name = sc.nextLine();
		for (int i=0;i<name.length();i++) {
			char ch = name.charAt(i);
			if (Character.isUpperCase(ch)) {
				result+=Character.toLowerCase(ch);
				
			}
			else {
				result+=Character.toUpperCase(ch);
				
				}
			
			
		}
		System.out.println(result);
		
		
		
	}

}

