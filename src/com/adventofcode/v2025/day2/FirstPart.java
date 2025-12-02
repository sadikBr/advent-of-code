package com.adventofcode.v2025.day2;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	public static long getSolution(String filePath) {
		System.out.println("Day 02 First Part.");
		var fileContent = AdventOfCodeUtils.readFile(filePath);
		var ranges = fileContent.split(",");

		long total = 0;
		for (var range : ranges) {
			var ids = range.split("-");
			long firstId = Long.parseLong(ids[0]);
			long secondId = Long.parseLong(ids[1]);

			for (var i = firstId; i <= secondId; i++) {
				var valid = isIdValid(Long.toString(i));

				if (!valid) {
					total += i;
				}
			}
		}

		return total;
	}

	private static boolean isIdValid(String id) {
		var middle = id.length() / 2;
		return !id.substring(0, middle).equals(id.substring(middle));
	}

}
