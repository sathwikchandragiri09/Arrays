package com.array;

import java.util.HashSet;
import java.util.Set;

public class Testarray11 {

	public static void main(String[] args) {
		int[] arr = { 1, 4, 2, 2, 3, 5 };

		Set<Integer> s = new HashSet<>();

		for (int a : arr) {
			s.add(a);

		}
		System.out.println(s);

	}

}
