package com.adventofcode.v2025.day5;

import java.util.HashSet;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	public static int getSolution(String filePath) {
		System.out.println("Day 05 First Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var data = fileContent.split("\n\n");

		final var ingredientRanges = data[0];
		final var availableIngredients = data[1];

		final var freshIds = new HashSet<Long>();
		for (final var ingredient : availableIngredients.split("\n")) {
			for (final var range : ingredientRanges.split("\n")) {
				final var ranges = range.split("-");
				final var min = Long.parseLong(ranges[0]);
				final var max = Long.parseLong(ranges[1]);

				final var ingredientId = Long.parseLong(ingredient);
				if (ingredientId >= min && ingredientId <= max) {
					freshIds.add(ingredientId);
				}
			}
		}

		return freshIds.size();
	}

}
