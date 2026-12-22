package String;
import java.util.*;
import java.util.regex.*;
public class removespacesfromstring {
	public static void main(String[] args) {
		String result = "";
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		result+=name.replaceAll("\\s+", "");
		System.out.println(result);
				
		
	}

}
