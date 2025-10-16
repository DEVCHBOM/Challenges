package com.ark.challenges;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Streams {

	public static void main(String[] args) {
		
		String input = "coding with zakaria";
		IntStream
		.range(1, 10)
		.skip(5)
		.forEach(x->System.out.println(x));
		Stream.of("zakaria","amine","hamza")
		.sorted()
		.findFirst()
		.ifPresent(System.out::println);
		
		
		
		
		
//		List<Integer> nums = Arrays.asList(4,5,6,7);
		
//		Stream<Integer> data = nums.stream();
//		Stream<Integer> dataMap =  data.map(n->n*2);
//		dataMap.forEach(n-> System.out.println(n));
//		nums.stream()
//			.filter(n -> n%2 == 1)
//			.sorted()
//			.map(n->n*2)
//			.forEach(n-> System.out.println(n));
		
		
	}
}
