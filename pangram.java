package String;
import java.util.*;
import java.util.regex.*;
public class pangram {//contains all the 26 alphabets in the sentence or word
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the text:");
		String str1 = sc.nextLine();
		str1=str1.toLowerCase();
		boolean pangram = true;
		for(char ch= 'a';ch<='z';ch++) {
			if(str1.indexOf(ch)==-1) {
				pangram = false;
				break;
			}
			
		}
		if(pangram) {
			System.out.println("The given sentence is a pangram");
		}
		else {
			System.out.println("The given sentence is not a pangram");
			
		}
		
	}
//the quick brown fox jumps over the lazy dog
//five boxing wizards jumps quickly
}

