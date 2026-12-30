package codechef;
import java.util.*;
public class exam {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age");
		int age = sc.nextInt();
		
		int minAge = sc.nextInt();
		System.out.println("Min age is:"+ minAge);
		int maxAge = sc.nextInt();
		System.out.println("Max age is:"+maxAge);
		if (age >= minAge && age < maxAge) {
			System.out.println("YES");
		}
		else {
			System.out.println("NO");
		
		}
		
		 
		
		
	}

}
