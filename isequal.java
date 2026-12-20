package twodarrays;
import java.util.*;
public class isequal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of row of 1st matrix: ");
		int row1= sc.nextInt();
		System.out.println("Enter the no of column of 1st matrix: ");
		int column1= sc.nextInt();
		int n[][] = new int[row1][column1];
		for(int i=0;i<row1;i++) {
			for(int j=0;j<column1;j++) {
				n[i][j] = sc.nextInt();
				
			}
		}
		System.out.println("Enter the no of row of 2nd matrix: ");
		int row2= sc.nextInt();
		System.out.println("Enter the no of column of 2nd matrix: ");
		int column2= sc.nextInt();
		int m[][] = new int[row2][column2];
		for(int i=0;i<row2;i++) {
			for(int j=0;j<column2;j++) {
				m[i][j] = sc.nextInt();
			}
		}
		boolean isequal = false;
		if (row1==row2 && column1==column2) {
			isequal=true;
		
			for(int i=0;i<row1;i++) {
				for(int j =0;j<column1;j++) {
					if (n[i][j] != m[i][j]) {
						isequal=false;
						break;
					}
					
				}
				if (!isequal) {
					break;
				}
				
			}
		}
		if(isequal) {
			System.out.println("The matrices are equal");
		}
		else {
			System.out.println("The matrices are not equal");
			
		}
				
		
	}
	

}
