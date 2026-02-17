package com.core;

import java.util.Arrays;
import java.util.Comparator;

public class FindSecondHighestNumberFromGiveIntegerArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] intArray = { 10, 2, 30, 4 };
		Arrays.stream(intArray).boxed();

//		System.out.println(Arrays.asList(Arrays.stream(intArray).boxed()).stream().sorted().skip(1).findFirst().get());
		System.out.println(Arrays.stream(intArray).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());
	}

}
