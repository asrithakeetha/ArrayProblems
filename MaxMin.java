package com.arrayspractice;
import java.util.Scanner;
public class MaxMin {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of array elements");
		int n = sc.nextInt();
		
		int arr[]= new int[n];
		for(int i=0; i<arr.length; i++) {
			System.out.println("Enter tha array elements");
			arr[i] = sc.nextInt();
			}
		
		int max = arr[0];
		for(int i=1; i<arr.length; i++) {
			
			if(arr[i] > max) {
				 max = arr[i];
				}
		}
		System.out.println("The maximun element " + max);
		
		
		int min = arr[0];
		for(int i=1; i<arr.length; i++) {
			
			if(arr[i] < min) {
				 min = arr[i];
				}
		}
		System.out.println("The minimun element " + min);
		
		// maximum Sum of  elements
		int sum=0;
	        for(int i=0; i<arr.length; i++) {
			sum = sum +  arr[i];}
			System.out.println("The sum of elements is " + sum);
					
		
	    int	add = sum + max;
		System.out.println("Maximum sum of elemenst " + add);
	
		//Minimum sum of elements
		int sub = sum - min;
		System.out.println("Minimum sum of elemenst " + sub);
	}

}
