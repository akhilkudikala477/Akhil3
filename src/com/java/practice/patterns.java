package com.java.practice;

import java.util.Scanner;

public class patterns {
	
	
	
	

	public static void main(String[] args) {
	/*	for (int i=1;i<=5;i++) {
			for (int s=1;s<=5-i;s++) {
				System.out.print(" ");
			}
			for (int j=1;j<=i*2-1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for (int i=4;i>=1;i--) {
			for (int s=1;s<=5-i;s++) {
				System.out.print(" ");
			}
			for (int j=1;j<=i*2-1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}*/
		Scanner sc =new Scanner(System.in);
		int number = sc.nextInt();
		if(number % 5==0) {
			System.out.println("divisible");
		}
			else{
				System.out.println("not divisible");
		}
	}

}
