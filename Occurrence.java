package com.arrayspractice;
import java.util.Scanner;
public class Occurrence {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number of elements");
	int n  = sc.nextInt();
	
	int arr[] = new int[n];
	for(int i=0; i<arr.length; i++) {
	System.out.println("Enter the array elements");
	arr[i] = sc.nextInt();
	}
	System.out.println();

	int count=0;
	System.out.println("Enter the target element");
	int target = sc.nextInt();
	for(int i=0; i<arr.length; i++) {
		if(arr[i] == target) {
			count++;
		}
	}
		System.out.println("count is " + count);
	
	}

}
