package String;
import java.util.regex.*;
public class Regex {
	//regex-regular expressions used to find specific values or characters present in the string
	public static void main(String[] args) {
		String s = "Madhu1234";
		Pattern p = Pattern.compile("[0-9]+");
		// check whether the pattern is there in this it is used to find the numbers present,+ is to find one or more time ,* 0 or more
		Matcher m = p.matcher(s);// USED TO COMPARE
		if(m.find()) {
			System.out.println("Number found:" +m.group());
			
			
			
		}
		
		
	}

}
