package arrayproblems;

public class leftrotation {
	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50,60};
		int n= arr.length;
		int k = 2; // times to rotate
		for(int r=1;r<=k;r++) {
			int first=arr[0]; //first is temporary which stores the first number
			for (int i=0;i<n-1;i++) {
				arr[i] = arr[i+1];
				
			}
			arr[n-1]=first;
			
		}
		for(int i=0; i<n;i++) {
			System.out.println(arr[i]+ " ");
			
		}
	}

}
