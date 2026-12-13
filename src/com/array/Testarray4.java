package com.array;

import java.util.Scanner;

public class Testarray4 {


	public static void main(String[] args) {
		int[] numbers = { 1, 3, 2, 4, 6, 8, 5, 10 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the element to search: ");
		int key = sc.nextInt();

		boolean status = false;

		for (int n : numbers) {
			if (n == key) {
				status = true;
				System.out.println("the element found: ");
				break;

			}
		}
		if (!status) {
			System.out.println("the element not found: ");

		}

	}

}
