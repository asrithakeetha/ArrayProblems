package com.arrayspractice;
import java.util.Scanner;
public class LargestNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of array elements");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		for(int i=0; i<arr.length; i++){
		arr[i] = sc.nextInt();	
		}
		System.out.println();
		
	   //Finding the largest element
		    int index=0;
			int largest = arr[0];
			for(int i=0; i<arr.length; i++) {
				if(arr[i] > largest) {
					largest = arr[i];
					index = i;
				}
			}
			System.out.println("Larget element is: " + largest );
			System.out.println("Larget element index is:" + index);
			
			//Finding the Smallest element
		    int index1=0;
			int largest1 = arr[0];
			for(int i=0; i<arr.length; i++) {
				if(arr[i] < largest1) {
					largest1 = arr[i];
					index1 = i;
				}
			}
			System.out.println("Smallest element is" + largest1 );
			System.out.println("Smallest element index is:" + index1);
		}
    
	}

