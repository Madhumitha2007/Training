package arrayproblems;
import java.util.*;
public class searcharray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int N=sc.nextInt();
		System.out.println("Enter the element to search");
		int M=sc.nextInt();
		int arr[] = new int[N];
		for(int i=0;i<N;i++) {
			arr[i]=sc.nextInt();
			
		}
		for(int i=0;i<N;i++) {
			if (arr[i]==M) {
				System.out.println("YES");
				return;
			}
		}
		System.out.println("NO");
		
		
		
		
	}

}
