package MethodProblems;
import java.util.*;
public class ReverseNumberUsingMethods {
	public static int ReverseNumber(int n) {
		int reversed = 0;
		while (n!=0) {
			int digit = n%10;
			reversed = reversed*10+digit;
			n/=10;
			
			
		}
		return reversed;
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter digits");
		int number = sc.nextInt();
		int result = ReverseNumber(number);
		System.out.println("The reversed number is :" + result);
	}
    

}
