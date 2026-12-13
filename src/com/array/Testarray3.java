package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class Testarray3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		String names[]=new String[4];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the elements :");
		
		for(int i=0;i<names.length;i++) {
			names[i]=sc.next();
		}
		
		for(int i=0;i<names.length;i++){
			if(names[i].startsWith("r")||names[i].endsWith("t")) {
				
			
			System.out.println(names[i]);
		}
		//System.out.println(Arrays.toString(names));


		
	}

}
}
