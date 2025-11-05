package com.arrayspractice;

import java.util.Scanner;

public class GratestElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the n value");
		int n = sc.nextInt();
		int var = 0;
		
		int ar[] = new int[n];
		for(int i=0; i<ar.length; i++){
			System.out.println("Enter values of index " + i);
			ar[i] = sc.nextInt();
		}
      for(int i=0; i<ar.length; i++) {
    	  
    	  if (ar[i] > ar[i+1]) {
    		  var=ar[i+1];
    		  System.out.println(var);
    	  }
    	  
    	  else {
    		  System.out.println(ar[i]);  
    	  }
      }
      System.out.println(var);
	}

}
