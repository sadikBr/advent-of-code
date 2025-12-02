package com.adventofcode.v2021.day1;

import java.util.Arrays;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	public static int getSolution(String filePath) {
		System.out.println("Day 02 Second Part.");
		var fileContent = AdventOfCodeUtils.readFile(filePath);
		var numbers = fileContent.split("\n");

		var total = 0;
		var prevSum = -1;
		for (int i = 0; i < numbers.length - 2; i++) {
			var numbersSubArray = getSlice(numbers, i);
			var sum = Arrays.stream(numbersSubArray).sum();

			if (prevSum != -1 && sum > prevSum) {
				total += 1;
			}
			prevSum = sum;
		}

		return total;
	}

	private static int[] getSlice(String[] numbers, int index) {
		return new int[] { Integer.parseInt(numbers[index]), Integer.parseInt(numbers[index + 1]),
				Integer.parseInt(numbers[index + 2]) };
	}

}
