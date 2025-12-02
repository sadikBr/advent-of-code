package com.adventofcode;

import com.adventofcode.v2025.day3.FirstPart;
import com.adventofcode.v2025.day3.SecondPart;

public class AdventOfCode {

	public static void main(String[] args) {
		System.out.println("====== Advent Of Code ======");

		var firstPartSolution = FirstPart.getSolution("v2025/day3/input.txt");

		System.out.println("First Part Solution: " + firstPartSolution);

		var secondPartSolution = SecondPart.getSolution("v2025/day3/input.txt");

		System.out.println("Second Part Solution: " + secondPartSolution);
	}

}
