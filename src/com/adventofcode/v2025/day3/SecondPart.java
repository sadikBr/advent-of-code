package com.adventofcode.v2025.day3;

import java.util.ArrayList;

import com.adventofcode.utils.AdventOfCodeUtils;

public class SecondPart {

	private static final int L = 12;

	public static long getSolution(String filePath) {
		System.out.println("Day 03 Second Part.");
		final var fileContent = AdventOfCodeUtils.readFile(filePath);
		final var banks = fileContent.split("\n");

		final var jolts = new ArrayList<Long>();
		for (final var bank : banks) {
			final var jolt = getMaxJoltValue(bank);
			jolts.add(jolt);
		}

		return jolts.stream().reduce(0L, (acc, el) -> acc + el);
	}

	private static long getMaxJoltValue(String line) {
		final var numbers = line.chars().map(c -> c - '0').toArray();
		final var N = numbers.length;

		final var DP = new long[L + 1][N];
		for (var i = 0; i < N; i++) {
			DP[1][i] = numbers[i];
		}

		final var maxPrev = new long[N];
		for (var k = 2; k <= L; k++) {
			maxPrev[k - 2] = DP[k - 1][k - 2];
			for (var i = k - 1; i < N; i++) {
				maxPrev[i] = Math.max(maxPrev[i - 1], DP[k - 1][i]);
			}
			for (var i = k - 1; i < N; i++) {
				final var maxPreviousValue = maxPrev[i - 1];
				DP[k][i] = maxPreviousValue * 10 + numbers[i];
			}
		}

		long maxJolt = -1;
		for (var i = L - 1; i < N; i++) {
			if (DP[L][i] > maxJolt) {
				maxJolt = DP[L][i];
			}
		}

		return maxJolt;
	}

}
