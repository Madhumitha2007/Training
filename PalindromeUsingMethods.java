package MethodProblems;
import java.util.*;
public class PalindromeUsingMethods {
	public static boolean Palindrome(int n) {
		int temporiginal = n;
		int reversed = 0;
		while(n!=0) {
			int digit = n%10;
			reversed = reversed * 10 +digit;
			n/=10;
			
			
		}return reversed == temporiginal;
		
		
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter digits:");
		int number = sc.nextInt();
		boolean result = Palindrome(number);
		System.out.println(result);
	}

}
