package com.arrayspractice;
import java.util.Scanner;
public class ArraysDemo {

	public static void main(String[] args) {
		//Taking the number of elements from user
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the n value");
		int n = sc.nextInt();
		int result = 0;
		
		int ar[] = new int[n];
		for(int i=0; i<ar.length; i++){
			System.out.println("Enter values of index " + i);
			ar[i] = sc.nextInt();
		}
		
		//printing the elements in an array
		System.out.println("printing the elements in an array");
		for(int i=0; i<ar.length; i++) {
			System.out.print(ar[i] + " ");
			}
		System.out.println();
		
		//printing the array in reverse order
		System.out.println("printing the array in reverse order");
       for(int i=ar.length-1; i>=0 ; i--) {
        	System.out.print(ar[i] + " ");
       }
       System.out.println();
       
       //sum of the elements in an array
       System.out.println("sum of the elements in an array");
      for(int i=0; i<ar.length; i++) {
   	   result += ar[i];
   	   }
      System.out.print(result);
	}

}
