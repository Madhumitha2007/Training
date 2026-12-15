package myprogram;
import java.util.Scanner;
public class name {

	public static void main(String[] args) {
		method stub
		Scanner s = new Scanner(System.in);
		System.out.println("First number");
		int num1 = s.nextInt();
		System.out.println("Second number");
		int num2 = s.nextInt();
		int sum = num1+num2;
		System.out.println("sum is :" + sum);
		
		s.close();
		
	}

}
