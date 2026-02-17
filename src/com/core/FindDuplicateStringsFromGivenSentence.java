package com.core;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicateStringsFromGivenSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String sentence = "Mohammed umer is working in capgemini is mujahid is ";

		String[] words = sentence.split(" ");
		Map<String, Long> map = Arrays.asList(words).stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(map);
//		Set<Map.Entry<String, Long>> entrySet = map.entrySet();
		List<Map.Entry<String, Long>> finalList = map.entrySet().stream().filter(m -> m.getValue() == 1).toList();
		List<Map.Entry<String, Long>> duplicateFinalList = map.entrySet().stream().filter(m -> m.getValue() > 1)
				.toList();
		Map.Entry<String, Long> firstNonDuplicateElement = map.entrySet().stream().filter(m -> m.getValue() == 1)
				.findFirst().get();
		System.out.println("Unique List = " + finalList);
		System.out.println("duplicateFinalList List = " + duplicateFinalList);
		System.out.println("First non duplicate element = " + firstNonDuplicateElement);
//		values.contains(words)

//		for (Map.Entry<String, Long> entry : map.entrySet()) {
//			System.out.println(entry.getKey() + " " + entry.getValue());
//		}
	}

}
