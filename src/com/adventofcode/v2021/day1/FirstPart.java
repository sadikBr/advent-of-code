package com.adventofcode.v2021.day1;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	public static int getSolution(String filePath) {
		System.out.println("Day 01 First Part.");
		var fileContent = AdventOfCodeUtils.readFile(filePath);
		var numbers = fileContent.split("\n");

		int count = 0;
		int prev = -1;
		for (int i = 0; i < numbers.length; i++) {
			var number = Integer.parseInt(numbers[i]);
			if (prev != -1 && number > prev) {
				count += 1;
			}

			prev = number;
		}

		return count;
	}

}
