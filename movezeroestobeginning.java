package arrayproblems;

public class movezeroestobeginning{
	public static void main (String[] args) {
		int arr[] = {6,5,0,9,13,0,21};
		int j=arr.length-1;
		for(int i = arr.length-1;i>=0;i--) {
			if (arr[i]!=0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] =temp;
				j--;
				
			}
		}
		for(int i =0; i<arr.length;i++) {
			System.out.println(arr[i]+ " ");
		}
		
		
	}

}
