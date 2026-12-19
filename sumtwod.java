package twodarrays;
import java.util.*;

public class sumtwod {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		int m[][]=new int[2][2];
		for(int i =0;i<2;i++) {
			for(int j = 0;j<2;j++) {
				m[i][j]=sc.nextInt();
			}
		}
		int n[][]=new int[2][2];
		for(int i =0;i<2;i++) {
			for(int j = 0;j<2;j++) {
				n[i][j]=sc.nextInt();
			}
		}
		int mn[][]=new int[2][2];
		for(int i =0;i<2;i++) {
			for(int j = 0;j<2;j++) {
				mn[i][j]=m[i][j]+n[i][j];
				System.out.print(mn[i][j]+ " ");
			}
			System.out.println();
		}
		
	}

}
