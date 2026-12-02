package com.adventofcode;

import com.adventofcode.v2026.day1.FirstPart;
import com.adventofcode.v2026.day1.SecondPart;
import java.util.logging.Logger;

public class AdventOfCode {

    public static final Logger LOGGER = Logger.getLogger(
        AdventOfCode.class.getName()
    );

    // Usage: java AdventOfCode.java year day part input-file
    public static void main(String[] args) {
        LOGGER.info("====== Advent Of Code ======");

        final var year = args[0];
        final var day = args[1];
        final var part = args[2];
        final var inputFile = args[3];

        final var methodArgument = "v" + year + "/day" + day + "/" + inputFile;
        var solution = 0L;

        if (part.equals("1")) {
            solution = FirstPart.getSolution(methodArgument);
        } else if (part.equals("2")) {
            solution = SecondPart.getSolution(methodArgument);
        }

        System.out.println("Solution: " + solution);
    }
}
