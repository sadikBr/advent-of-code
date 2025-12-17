package com.adventofcode.v2025.day6;

import java.util.ArrayList;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	public static Long getSolution(String filePath) {
		System.out.println("Day 06 Second Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var lines = fileContent.split("\n");

		final var operations = lines[lines.length - 1];
		var columns = new ArrayList<ArrayList<String>>();

		final var column = new ArrayList<String>();
		var index = 0;
		for (var i = 0; i < operations.length(); i++) {
			if (operations.charAt(i) != ' ' && i != 0) {
				index = i;
				columns.add((ArrayList<String>) column.clone());
				column.clear();
			}

			if (i < operations.length() - 1 && operations.charAt(i + 1) != ' ') {
				for (final var line : lines) {
					column.add(line.substring(index, i));
				}
			}
		}

		for (final var line : lines) {
			column.add(line.substring(index, line.length()));
		}
		columns.add(column);

		columns = restructureColumns(columns);

		var total = 0L;

		final var operationsList = operations.split("\s+");
		for (var i = 0; i < columns.size(); i++) {
			final var exp = columns.get(i);
			total += evaluate(exp, "+".equals(operationsList[i]));
		}

		return total;
	}

	private static ArrayList<ArrayList<String>> restructureColumns(ArrayList<ArrayList<String>> columns) {
		final var newColumns = new ArrayList<ArrayList<String>>();
		for (final var c : columns) {
			final var newColumn = new ArrayList<String>();

			for (var j = 0; j < c.get(0).length(); j++) {
				var s = "";
				for (var i = 0; i < c.size() - 1; i++) {
					final var target = c.get(i);
					s += target.charAt(j);
				}
				newColumn.add(s);
			}

			newColumns.add((ArrayList<String>) newColumn.clone());
			newColumn.clear();
		}
		return newColumns;
	}

	private static long evaluate(ArrayList<String> expression, boolean isAddition) {
		var total = isAddition ? 0L : 1L;

		for (final var value : expression) {
			final var parsedValue = Long.parseLong(value.trim());
			total = isAddition ? total + parsedValue : total * parsedValue;
		}

		return total;
	}

}
