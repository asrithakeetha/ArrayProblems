package com.arrayspractice;
import java.util.Scanner;
public class FirstHalfElements {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the n value");
	int n = sc.nextInt();
	
	
	int ar[] = new int[n];
	for(int i=0; i<ar.length; i++){
		ar[i] = sc.nextInt();
	}
	System.out.println("Printing All values");
	for(int i=0; i<ar.length; i++) {
	     
	    	 System.out.print(ar[i]+" ");
	}
	System.out.println();

	//Even index elements
	System.out.println("Even index elements");
	for(int i=0; i<ar.length; i++) {
     if(i%2==0) {
    	 System.out.print(ar[i]+" ");
     }
     
	}
	System.out.println();
	//Odd index elements
	System.out.println("Odd index elements");
	for(int i=0; i<ar.length; i++) {
	     if(i%2!=0) {
	    	 System.out.print(ar[i] + " ");
	}
	}
	System.out.println();

	//Even elements
	System.out.println("Even elements in an array");
	for(int i=0; i<ar.length; i++) {
	     if(ar[i]%2==0) {
	    	 System.out.print(ar[i] + " ");
	     }
	}
	System.out.println();
	//odd elements
	System.out.println("odd elements in an array");
	for(int i=0; i<ar.length; i++) {
	     if(ar[i]%2!=0) {
	    	 System.out.print(ar[i] + " ");
	     }
	}
	}
}
	
	
	


