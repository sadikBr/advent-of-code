package com.adventofcode.v2026.day2;

import com.adventofcode.utils.AdventOfCodeUtils;
import java.util.HashMap;
import java.util.Map;

public class SecondPart {

    public static long getSolution(String filePath) {
        System.out.println("Day 02 Second Part.");
        var fileContent = AdventOfCodeUtils.readFile(filePath);
        var lines = fileContent.split("\n");
        var program = lines[0].strip();

        final var sequence = "roygbv";
        final var sequenceLength = sequence.length();

        Map<Character, Integer> remaining = new HashMap<>();
        for (int i = 0; i < program.length(); i++) {
            char c = program.charAt(i);
            remaining.put(c, remaining.getOrDefault(c, 0) + 1);
        }

        var distance = 0L;
        var sequencePointer = 0;

        for (int i = 0; i < program.length(); i++) {
            char bestChar = 0;
            int maxSteps = -1;

            for (int offset = 0; offset < sequenceLength; offset++) {
                int candidateIndex =
                    (sequencePointer + offset) % sequenceLength;
                char candidate = sequence.charAt(candidateIndex);

                if (remaining.getOrDefault(candidate, 0) > 0) {
                    int steps = offset == 0 ? sequenceLength : offset;
                    if (steps > maxSteps) {
                        maxSteps = steps;
                        bestChar = candidate;
                    }
                }
            }

            if (bestChar == 0) {
                throw new IllegalStateException(
                    "No remaining valid characters to select."
                );
            }

            remaining.put(bestChar, remaining.get(bestChar) - 1);
            sequencePointer = (sequencePointer + maxSteps) % sequenceLength;
            distance += maxSteps;
        }

        return distance;
    }
}
