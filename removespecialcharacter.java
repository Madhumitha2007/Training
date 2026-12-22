package String;
import java.util.regex.*;
public class removespecialcharacter {
	public static void main(String[] args) {
		String n = "Madhu@9025";
		String result = n.replaceAll("[^a-zA-z0-9]","");
		//^-not,[^a-zA-z0-9]-selects the specified character,""-stores the selected character in a string and removes the character 
		System.out.println(result);
		
		
	}	

}
