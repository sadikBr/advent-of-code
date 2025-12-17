package com.adventofcode;

import java.util.logging.Level;
import java.util.logging.Logger;

import com.adventofcode.v2025.day9.FirstPart;
import com.adventofcode.v2025.day9.SecondPart;

public class AdventOfCode {

	public static final Logger LOGGER = Logger.getLogger(AdventOfCode.class.getName());

	public static void main(String[] args) {
		LOGGER.info("====== Advent Of Code ======");

		final var firstPartSolution = FirstPart.getSolution("v2025/day9/input.txt");

		LOGGER.log(Level.INFO, "First Part Solution: {0}", firstPartSolution);

		final var secondPartSolution = SecondPart.getSolution("v2025/day9/input.txt");

		LOGGER.log(Level.INFO, "Second Part Solution: {0}", secondPartSolution);
	}

}
