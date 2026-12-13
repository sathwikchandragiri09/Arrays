package com.sorting;

import java.util.Arrays;

public class Mergesort {

	static void divide(int[] arr) {

		if (arr.length <= 1) {
			return;
		}

		int mid = arr.length / 2;

		int[] left = new int[mid];
		int[] right = new int[arr.length - mid];

		for (int i = 0; i < left.length; i++) {
			left[i] = arr[i];
		}

		for (int i = 0; i < right.length; i++) {
			right[i] = arr[mid + i];
		}

		divide(left);
		System.out.println("LEFT :" + Arrays.toString(left));
		divide(right);
		System.out.println("RIGHT :" + Arrays.toString(right));

		mergesort(left, right, arr);

	}

	static void mergesort(int[] left, int[] right, int[] arr) {
		int i = 0;
		int j = 0;
		int k = 0;
		while (i < left.length && j < right.length) {
			if (left[i] < right[j]) {
				arr[k++] = left[i++];

			} else {
				arr[k++] = right[j++];

			}

		}
		while (i < left.length) {
			arr[k++] = left[i++];

		}
		while (j < right.length) {
			arr[k++] = right[j++];

		}

	}

	public static void main(String[] args) {

		System.out.println("main method started");
		int[] arr = { 3, 7, 5, 8 };

		divide(arr);

		System.out.println("After sorting:");
		System.out.println(Arrays.toString(arr));

	}

}
