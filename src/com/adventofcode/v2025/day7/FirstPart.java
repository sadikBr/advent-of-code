package com.adventofcode.v2025.day7;

import java.util.HashSet;
import java.util.logging.Logger;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	private static final Logger LOGGER = Logger.getLogger(FirstPart.class.getName());

	private FirstPart() {
	}

	public static int getSolution(String filePath) {
		LOGGER.info("Day 07 First Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var lines = fileContent.split("\n");

		final var positions = new HashSet<Integer>();
		final var startPosition = lines[0].indexOf('S');
		positions.add(startPosition);

		var splitCount = 0;
		for (var i = 1; i < lines.length; i++) {
			final var itemsToRemove = new HashSet<Integer>();
			final var itemsToAdd = new HashSet<Integer>();
			for (final var x : positions) {
				if (lines[i].charAt(x) == '^') {
					splitCount += 1;
					itemsToAdd.add(x - 1);
					itemsToAdd.add(x + 1);
					itemsToRemove.add(x);
				}
			}

			positions.addAll(itemsToAdd);

			for (final var item : itemsToRemove) {
				positions.remove(item);
			}
		}

		return splitCount;
	}

}
