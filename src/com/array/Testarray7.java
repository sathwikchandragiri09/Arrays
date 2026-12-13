package com.array;

public class Testarray7 {

	public static void main(String[] args) {
		int [][] arr = {{1,2,3,4,5},{2,3,4,},{1,2}};
		System.out.println(arr);
		for(int[]a1:arr) {
			for(int a:a1) {
				System.out.print(a+"");
		}
			System.out.println();
	}

	}}
