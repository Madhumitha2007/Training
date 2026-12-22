package String;
import java.util.regex.*;
import java.util.*;
public class removespecialcharacter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String n = sc.nextLine();
		
		String result = n.replaceAll("[^a-zA-z0-9]","");
		//^-not,[^a-zA-z0-9]-selects the specified character,""-stores the selected character in a string and removes the character 
		System.out.println(result);
		
		
	}	

}
