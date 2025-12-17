package com.adventofcode.v2025.day9;

import java.util.ArrayList;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	private FirstPart() {
	}

	public static long getSolution(String filePath) {
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var lines = fileContent.split("\n");
		final var locations = new ArrayList<long[]>();

		for (final var line : lines) {
			final var location = new long[2];
			final var values = line.split(",");
			location[0] = Long.parseLong(values[0]);
			location[1] = Long.parseLong(values[1]);

			locations.add(location);
		}

		var maxArea = 0L;

		for (var i = 0; i < locations.size() - 1; i++) {
			for (var j = i + 1; j < locations.size(); j++) {
				final var location = locations.get(i);
				final var other = locations.get(j);

				final var width = Math.abs(location[0] - other[0]) + 1;
				final var height = Math.abs(location[1] - other[1]) + 1;

				final var area = width * height;
				if (area > maxArea) {
					maxArea = area;
				}
			}
		}

		return maxArea;
	}

}
