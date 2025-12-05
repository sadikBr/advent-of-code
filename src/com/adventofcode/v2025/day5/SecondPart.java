package com.adventofcode.v2025.day5;

import java.util.ArrayList;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	private static class Range {

		public long min;
		public long max;

		public Range(String range) {
			final var ends = range.split("-");
			min = Long.parseLong(ends[0]);
			max = Long.parseLong(ends[1]);
		}

		public Range(long min, long max) {
			this.min = min;
			this.max = max;
		}

	}

	public static Long getSolution(String filePath) {
		System.out.println("Day 05 Second Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var data = fileContent.split("\n\n");

		final var ranges = new ArrayList<Range>();
		final var nonOverlappingRanges = new ArrayList<Range>();

		for (final var range : data[0].split("\n")) {
			ranges.add(new Range(range));
		}

		ranges.sort((a, b) -> Long.compare(a.min, b.min));
		nonOverlappingRanges.add(ranges.get(0));

		for (var i = 1; i < ranges.size(); i++) {
			final var currentRange = ranges.get(i);
			final var target = nonOverlappingRanges.getLast();

			if (isOverlapping(currentRange, target)) {
				final var newRange = getNewRange(currentRange, target);
				nonOverlappingRanges.remove(target);
				nonOverlappingRanges.add(newRange);
			} else {
				nonOverlappingRanges.add(currentRange);
			}
		}

		return calculateTotalIngredients(nonOverlappingRanges);
	}

	private static Long calculateTotalIngredients(ArrayList<Range> ranges) {
		Long total = 0L;

		for (final var range : ranges) {
			total += range.max - range.min + 1;
		}

		return total;
	}

	private static Range getNewRange(Range currentRange, Range nextRange) {
		final var minLeftEnd = Math.min(currentRange.min, nextRange.min);
		final var maxRightEnd = Math.max(currentRange.max, nextRange.max);

		return new Range(minLeftEnd, maxRightEnd);
	}

	public static boolean isOverlapping(Range currentRange, Range nextRange) {
		final var notOverlapping = currentRange.min > nextRange.max || currentRange.max < nextRange.min;

		return !notOverlapping;
	}

}
