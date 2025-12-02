package com.adventofcode.v2025.day2;

import java.util.stream.Stream;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	public static Long getSolution(String filePath) {
		System.out.println("Day 02 Second Part.");
		var fileContent = AdventOfCodeUtils.readFile(filePath);
		var ranges = fileContent.split(",");

		long total = 0;
		for (var range : ranges) {
			var ids = range.split("-");
			long firstId = Long.parseLong(ids[0]);
			long secondId = Long.parseLong(ids[1]);

			for (var i = firstId; i <= secondId; i++) {
				var valid = isIdValidBetterVersion(Long.toString(i));

				if (!valid) {
					total += i;
				}
			}
		}

		return total;
	}

	public static boolean isIdValidBetterVersion(String id) {
		String doubleId = id + id;
		String searchSpace = doubleId.substring(1, doubleId.length() - 1);

		return !searchSpace.contains(id);
	}

	public static boolean isIdValidRegExp(String id) {
		String repititionRegExp = "^(\\d+)\\1+$";
		return !id.matches(repititionRegExp);
	}

	public static boolean isIdValid(String id) {
		var factor = 2;
		var length = id.length() / factor;

		while (length > 0) {
			var partsCount = (int) Math.ceil((float) id.length() / (float) length);
			var parts = new String[partsCount];

			for (var i = 0; i < partsCount; i++) {
				String part;

				if ((i + 1) * length < id.length()) {
					part = id.substring(i * length, (i + 1) * length);
				} else {
					part = id.substring(i * length);
				}

				parts[i] = part;
			}

			var first = parts[0];
			if (Stream.of(parts).allMatch(s -> s.equals(first))) {
				return false;
			}

			factor += 1;
			length = id.length() / factor;
		}

		return true;
	}

}
