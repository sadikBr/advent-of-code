package com.adventofcode.v2026.day1;

import com.adventofcode.utils.AdventOfCodeUtils;

import java.util.ArrayList;

public class SecondPart {

	public static int getSolution(String filePath) {
		System.out.println("Day 01 First Part.");
		var fileContent = AdventOfCodeUtils.readFile(filePath);
		var lines = fileContent.split("\n");

		var numbers = new ArrayList<String>();
		var occurrences = new ArrayList<Integer>();

		for (var line : lines) {
			if (!numbers.contains(line)) {
				numbers.add(line);
				occurrences.add(0);
			}

			var index = numbers.indexOf(line);
			occurrences.set(index, occurrences.get(index) + 1);
		}

		for (var i = 0; i < numbers.size() - 1; i += 1) {
			for (var j = i + 1; j < numbers.size(); j += 1) {
				if (occurrences.get(i) > occurrences.get(j)) {
					// sort numbers
					var tempNumber = numbers.get(i);
					numbers.set(i, numbers.get(j));
					numbers.set(j, tempNumber);

					// sort occurrences
					var tempOccurrence = occurrences.get(i);
					occurrences.set(i, occurrences.get(j));
					occurrences.set(j, tempOccurrence);
				}
			}
		}

		var result = numbers.subList(0, 3).stream().map(Integer::parseInt).toList();

		return result.get(0) * result.get(1) * result.get(2);
	}

}
