package com.sorting;

import java.util.Arrays;

public class Bubblesorting {

	public static void main(String[] args) {

		int[] arr = { 7, 40000, 100000, 4, 6, 3, 9, 10, 11, 200, 50000 };
		System.out.println("Before sorted: ");
		System.out.println(Arrays.toString(arr));
		int temp = 0;
		int count1 = 0;
		int count2 = 0;

		for (int i = 0; i < arr.length - 1; i++) {
			count1++;
			boolean flag = false;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				count2++;
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					flag = true;
				}
			}
			if (!flag) {
				break;
			}
		}

		System.out.println("After sorted: ");
		System.out.println(Arrays.toString(arr));

	}

}
