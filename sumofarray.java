package arrayproblems;
import java.util.*;

public class sumofarray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[] arr = new int[5];
		System.out.println("Enter array elements");
		for (int i=0; i<arr.length;i++) {
			arr[i] = sc.nextInt();
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			
		}
	}
	

}
