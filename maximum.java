package myprogram;
import java.util.*;

public class maximum {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int a = s.nextInt();
		int b = s.nextInt();
		int c = s.nextInt();
		int d = s.nextInt();
		int max =  (a>b) ? a : b;
		max = (max>c) ? max : c;
		max = (max>d) ? max : d;
		System.out.println("Maximum :" + max);
	
		
		
		
	}
		
	
	
	

}
