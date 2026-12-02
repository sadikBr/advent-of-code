package com.adventofcode.v2026.day2;

import com.adventofcode.utils.AdventOfCodeUtils;

public class FirstPart {

    public static long getSolution(String filePath) {
        System.out.println("Day 02 First Part.");
        var fileContent = AdventOfCodeUtils.readFile(filePath);
        var lines = fileContent.split("\n");
        var program = lines[0];

        final var sequence = "roygbv";
        final var sequenceLength = sequence.length();

        var distance = 0L;
        var sequencePointer = 0;

        for (var i = 0; i < program.length(); i += 1) {
            final var target = program.charAt(i);
            var steps = 0;

            do {
                sequencePointer = (sequencePointer + 1) % sequenceLength;
                steps += 1;
            } while (sequence.charAt(sequencePointer) != target);

            distance += steps;
        }

        return distance;
    }
}
