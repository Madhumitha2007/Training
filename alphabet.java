package myprogram;
import java.util.*;

public class alphabet {



	    public static void main(String[] args) {
	        
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a character: ");
	        
	        char ch = sc.next().charAt(0);

	        
	        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
	            System.out.println(ch + " is an Alphabet.");
	        } else {
	            System.out.println(ch + " is Not an Alphabet.");
	        }

	        sc.close(); 
	    }
	}
