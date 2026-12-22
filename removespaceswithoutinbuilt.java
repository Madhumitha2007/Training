package String;
import java.util.*;
import java.util.regex.*;
public class removespaceswithoutinbuilt {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1 = sc.nextLine();
		String result = "";
		char[] name = str1.toCharArray();
		for(char ch:name) {
			if (ch != ' ') {
				result+=ch;
				
			}
			
		}
		System.out.println(result);
	}

}
