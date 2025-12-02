package com.adventofcode.v2025.day1;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	private static final int MAX_VALUE = 100;

	public static int getSolution(String filePath) {
		System.out.println("Day 01 Second Part.");
		var fileContent = AdventOfCodeUtils.readFile(filePath);
		var lines = fileContent.split("\n");

		var count = 0;
		var currentRotation = 50;
		for (var line : lines) {
			var direction = line.charAt(0);
			var rotation = Integer.parseInt(line.substring(1));

			count += rotation / MAX_VALUE;
			rotation = rotation % MAX_VALUE;

			if (direction == 'L') {
				if (currentRotation > 0 && currentRotation - rotation <= 0) {
					count += 1;
				}
				currentRotation = (currentRotation - rotation + MAX_VALUE) % MAX_VALUE;
			} else {
				if (currentRotation > (currentRotation + rotation) % MAX_VALUE) {
					count += 1;
				}
				currentRotation = (currentRotation + rotation) % MAX_VALUE;
			}
		}

		return count;
	}

}
