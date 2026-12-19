package twodarrays;
import java.util.*;

public class multiplytwod {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		int m[][] = new int[2][2];
		for(int i = 0; i < 2; i++) {
			for(int j = 0; j < 2; j++) {
				m[i][j] = sc.nextInt();
			}
		}

		int n[][] = new int[2][2];
		for(int i = 0; i < 2; i++) {
			for(int j = 0; j < 2; j++) {
				n[i][j] = sc.nextInt();
			}
		}
		
		int mn[][] = new int[2][2];
		for(int i = 0; i < 2; i++) {
			for(int j = 0; j < 2; j++) {
				for(int k = 0; k < 2; k++) {
					mn[i][j] += m[i][k] * n[k][j];
				}
				System.out.print(mn[i][j] + " "); 
			}
			System.out.println();
		}
		
		sc.close();
	}
}
