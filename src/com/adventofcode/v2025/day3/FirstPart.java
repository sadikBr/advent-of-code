package com.adventofcode.v2025.day3;

import java.util.ArrayList;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	public static int getSolution(String filePath) {
		System.out.println("Day 03 First Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var banks = fileContent.split("\n");

		final var jolts = new ArrayList<Integer>();
		for (final var bank : banks) {
			final var jolt = getMaxJoltValue(bank);
			jolts.add(jolt);
		}

		return jolts.stream().reduce(0, (acc, el) -> acc + el);
	}

	private static int getMaxJoltValue(String line) {
		final var numbers = line.chars().map(c -> c - '0').toArray();

		var max = -1;
		for (var i = 0; i < numbers.length - 1; i++) {
			for (var j = i + 1; j < numbers.length; j++) {
				final var jolt = numbers[i] * 10 + numbers[j];

				if (jolt > max) {
					max = jolt;
				}
			}
		}

		return max;
	}

}
