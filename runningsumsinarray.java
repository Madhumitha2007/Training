package arrayproblems;
import java.util.*;
public class runningsumsinarray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int n = sc.nextInt();
		int m[] = new int[n];
		for(int i=0;i<n;i++) {
			m[i] = sc.nextInt();
			
			
		}
		for(int i=1;i<n;i++) {
			m[i] = m[i]+m[i-1];

		}
		for(int i=0;i<n;i++) {
			System.out.println(m[i] + " ");
		}
		
		
		
		
		
	}
	
	
	
	
	

}
