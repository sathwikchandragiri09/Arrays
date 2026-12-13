package com.twopointer;

import java.util.Scanner;

public class Slidingwindows {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int[] user = { 10, 20, 30, 40, 50, 60, 70 };
		System.out.println("Enter window size: ");
		int days =sc.nextInt();
		int windowsum = 0;
		int avg = 0;

		for (int i = 0; i < days; i++) {
			windowsum = windowsum + user[i];
		}

		avg = windowsum / days;
		System.out.println("The first windowsum :" + windowsum);
		System.out.println("avg of first 3 days:" + avg);

		for (int i = 1; i <= user.length-days; i++) {
			windowsum = windowsum - user[i - 1];
			windowsum = windowsum + user[i + days - 1];
			System.out.println("Total visiters windowsum:" + windowsum);
			System.out.println("avg of first 3 days:" + avg);
			avg = windowsum / days;
			System.out.println("avg is:" + avg);

		}

	}

}
