package com.array;

public class Testarr1 {

	public static void main(String[] args) {
		int[] marks = { 99, 97, 96, 98 };

		int sum = 0;
		int avg = 0;

		for (int i = 0; i < marks.length; i++) {
			sum = sum + marks[i];
		}
		avg=sum/marks.length;

		System.out.println("sum of all marks:" + sum);
		System.out.println("avg of all marks:" + avg);

	}

}
