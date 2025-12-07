package com.adventofcode;

import com.adventofcode.v2025.day8.FirstPart;
import com.adventofcode.v2025.day8.SecondPart;

public class AdventOfCode {

	public static void main(String[] args) {
		System.out.println("====== Advent Of Code ======");

		final var firstPartSolution = FirstPart.getSolution("v2025/day8/input-sample.txt");

		System.out.println("First Part Solution: " + firstPartSolution);

		final var secondPartSolution = SecondPart.getSolution("v2025/day8/input-sample.txt");

		System.out.println("Second Part Solution: " + secondPartSolution);
	}

}
