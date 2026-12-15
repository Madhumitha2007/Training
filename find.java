package myprogram;
import java.util.*;
public class find {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
			System.out.println(ch + " is a alphabet");
			
		}
		else if (ch >= '0' && ch <= '9') {
			System.out.println(ch + " is a number");
			
		}
		else {
			System.out.println(ch + "is a character");
		}
		
		
	}

}
