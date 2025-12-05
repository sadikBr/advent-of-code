package com.adventofcode.v2025.day4;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	private static String[][] diagram;

	public static int getSolution(String filePath) {
		System.out.println("Day 04 First Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var lines = fileContent.split("\n");

		diagram = new String[lines.length][lines[0].length()];

		for (var i = 0; i < lines.length; i++) {
			final var line = lines[i];
			final var chars = line.split("");

			for (var j = 0; j < chars.length; j++) {
				diagram[i][j] = chars[j];
			}
		}

		var paperRollsCount = 0;
		for (var i = 0; i < lines.length; i++) {
			final var line = lines[i];
			final var chars = line.split("");

			for (var j = 0; j < chars.length; j++) {
				if (!"@".equals(diagram[i][j])) {
					continue;
				}
				final var adjacents = getNumberOfAdjacentPaperRoles(i, j);

				if (adjacents < 4) {
					paperRollsCount += 1;
				}
			}
		}

		return paperRollsCount;
	}

	private static int getNumberOfAdjacentPaperRoles(int x, int y) {
		var count = 0;
		for (var i = -1; i < 2; i++) {
			for (var j = -1; j < 2; j++) {
				final var adjacentX = x + i;
				final var adjacentY = y + j;

				if (adjacentX == x && adjacentY == y) {
					continue;
				}
				if (adjacentX < 0 || adjacentY < 0 || adjacentX >= diagram[0].length || adjacentY >= diagram.length) {
					continue;
				}

				final var cell = diagram[adjacentX][adjacentY];

				if ("@".equals(cell)) {
					count += 1;
				}

			}
		}
		return count;
	}

}
