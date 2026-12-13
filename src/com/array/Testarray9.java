package com.array;

public class Testarray9 {

	public static void main(String[] args) {
		int[] arr = { 1, 4, 2, 5, 9, 2, 1, 2, 3, 4 };
		for (int i = 0; i < arr.length; i++) {
			boolean duplicate = false;

			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					duplicate = true;
					break;

				}
			}

			if (!duplicate) {
				System.out.print(arr[i] + " ");
			}
		}
	}

}
