package com.array;

import java.util.Scanner;

public class Testarray5 {

	public static void main(String[] args) {
		int[]numbers= {1,1,3,5,8,9,5,9};
		int count=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the element: ");
		int element = sc.nextInt();
		
		
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]==element) {
				count++;
				
			}
		}
		
		System.out.println("the given element is+:"+count);
		
	}

}
