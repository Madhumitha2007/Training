package String;
import java.util.*;
import java.util.regex.*;
public class validatetendigitmobilenumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter mobile number");
		String mobile = sc.nextLine();
		if(mobile.matches("[0-9]{10}")){
			System.out.println("Valid mobile number");
		}
		else {
			System.out.println("Invalid mobile number");
			
		}
	}
}
