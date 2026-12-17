package trypatterns;
import java.util.*;

public class rightangletriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		// i=1, stars=1,j=1,i<=1 so *,j++
					// i=2, stars=2,
					// i=3, stars=3
					// i=4, stars=4aaaaaaaaaaaaaaaaaa7 
					// i=5, stars=5
		for (int i=1; i<= n; i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
				
						
			}
			System.out.println();
		}
			
			
	}

}
