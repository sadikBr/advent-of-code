package com.adventofcode.v2025.day7;

import java.util.Arrays;
import java.util.logging.Logger;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	private static final Logger LOGGER = Logger.getLogger(SecondPart.class.getName());

	private static String[] lines;
	private static long[][] memo;

	private SecondPart() {
	}

	public static long getSolution(String filePath) {
		LOGGER.info("Day 07 Second Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		lines = fileContent.split("\n");

		final var startPosition = lines[0].indexOf('S');
		memo = new long[lines.length][lines[0].length()];
		for (var i = 0; i < lines.length; i++) {
			Arrays.fill(memo[i], -1);
		}

		return getNumberOfTimelines(1, startPosition);
	}

	private static long getNumberOfTimelines(int y, int x) {
		if (memo[y][x] != -1) {
			return memo[y][x];
		}

		if (y == lines.length - 1) {
			memo[y][x] = 1;
			return 1;
		}

		var total = 0L;

		if (lines[y].charAt(x) == '^') {
			total += getNumberOfTimelines(y + 1, x - 1);
			total += getNumberOfTimelines(y + 1, x + 1);
		} else {
			total += getNumberOfTimelines(y + 1, x);
		}

		memo[y][x] = total;
		return total;
	}

}
