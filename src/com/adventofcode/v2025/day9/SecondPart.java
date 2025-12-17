package com.adventofcode.v2025.day9;

import java.util.ArrayList;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	private SecondPart() {
	}

	public static long getSolution(String filePath) {
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var lines = fileContent.split("\n");
		final var locations = getValidLocations(lines);

		final var maxArea = 0L;

		return maxArea;
	}

	private static ArrayList<Long> getValidLocations(String[] lines) {
		final var locations = new ArrayList<Long>();

		return locations;
	}
}
