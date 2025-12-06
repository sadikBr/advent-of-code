package com.adventofcode.v2025.day6;

import java.util.ArrayList;
import java.util.HashMap;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

	public static Long getSolution(String filePath) {
		System.out.println("Day 06 First Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var lines = fileContent.split("\n");

		final var operationsString = lines[lines.length - 1];
		final var operations = operationsString.split("\s+");
		final var numbers = new ArrayList<ArrayList<Long>>();

		for (var i = 0; i < lines.length - 1; i++) {
			final var line = lines[i];
			final var stringNumbers = line.split("\s+");
			final var parsedNumbers = new ArrayList<Long>();

			for (final var string : stringNumbers) {
				if (string.isBlank()) {
					continue;
				}
				parsedNumbers.add(Long.parseLong(string));
			}
			numbers.add(parsedNumbers);
		}

		final var expressions = new HashMap<Integer, String>();

		for (var i = 0; i < numbers.size(); i++) {
			final var nestedList = numbers.get(i);
			for (var j = 0; j < nestedList.size(); j++) {
				if (!expressions.containsKey(j)) {
					expressions.put(j, nestedList.get(j).toString());
				} else {
					expressions.put(j, expressions.get(j) + operations[j] + nestedList.get(j));
				}
			}
		}

		var total = 0L;

		for (final var expression : expressions.values()) {
			total += evaluate(expression, expression.contains("+"));
		}

		return total;
	}

	private static long evaluate(String expression, boolean isAddition) {
		var total = isAddition ? 0L : 1L;

		for (final var numberString : expression.split("[+*]")) {
			final var number = Long.parseLong(numberString);

			total = isAddition ? total + number : total * number;
		}

		return total;
	}

}
