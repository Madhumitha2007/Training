package String;
import java.util.*;
import java.util.regex.*;
public class toggleStringwithoutinbuilt {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String result="";
		System.out.println("Enter the string:");
		String name = sc.nextLine();
		for(int i=0;i<name.length();i++) {
			char ch = name.charAt(i);
			if (ch>='A' && ch<='Z') {
				result+=(char)(ch -'A'+'a');
				
				
			}
			else if (ch>='a'&& ch<='z'){
				result+=(char)(ch -'a'+'A');
				
				
			}
			else {
				result+=ch;
			}
		}
		System.out.println(result);
		
		
		
	}

}
