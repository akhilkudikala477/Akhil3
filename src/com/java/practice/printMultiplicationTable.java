package com.java.practice;

import java.util.Iterator;

public class printMultiplicationTable {

	public static void main(String[] args) {

		for (int i = 1; i <= 10; i++) {
			System.out.printf("%d*%d=%d", 6, i, 6 * i).println();
		}

		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				System.out.print("*");

			}
			System.out.println();

		}
	}
}
