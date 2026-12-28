package MethodProblems;
import java.util.*;
public class ArraySumUsingMethods {
	public static int SumOfArray(int arr[]) {
		int sum = 0;
		for(int i =0;i<arr.length;i++) {
			sum+=arr[i];
			
			
		}return sum;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		int n = sc.nextInt();
		System.out.println("Enter the array Elements");
		int array[] = new int[n];
		for (int i = 0;i<n;i++) {
			array[i] = sc.nextInt();
			
			
			
		}
		int result = SumOfArray(array);
		System.out.println(result);
	}

}
