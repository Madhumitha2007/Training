package twodarrays;
import java.util.*;
public class interchange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of rows:");
		int n = sc.nextInt();
		System.out.println("Enter the number of columns:");
		int m = sc.nextInt();
		int arr[][] = new int[n][m];
		System.out.println("Enter the array elements");
		for (int i = 0; i<n;i++) {
			for(int j=0;j<m;j++) {
				
				arr[i][j]=sc.nextInt();
			}
			
			
		}
		int transpose[][]=new int[n][m];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				transpose[j][i]= arr[i][j];
				
			}
		}
		System.out.println("Tranpose");
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(transpose[i][j]+ " ");
			}
			System.out.println();
		}
		
	}

}
