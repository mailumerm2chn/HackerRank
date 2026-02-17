package com.core;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountNumberOfOccurrenceOfCharactersOfGivenString {

	public static void main(String args[]) {

		String s = "Mohammed";
		HashMap<Character, Integer> hashMap = new HashMap<>();
		char[] charArray = s.toCharArray();
		for (char c : charArray) {
			hashMap.put(c, hashMap.getOrDefault(c, 0) + 1);
		}
		System.out.println(hashMap);

//		charArray
//		charArray.
//		Arrays.stream(charArray);
//		List<char[]> asList = 
		Map<Character, Long> map = s.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println("map = " + map);

	}
}
