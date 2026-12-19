package arrayproblems;

public class movezeroestoend {
	public static void main (String[] args) {
		int arr[] = {6,5,0,9,13,0,21};
		int j=0;
		for(int i = 0;i<arr.length;i++) {
			if (arr[i]!=0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] =temp;
				j++;
				
			}
		}
		for(int i =0; i<arr.length;i++) {
			System.out.println(arr[i]+ " ");
		}
		
		
	}

}
