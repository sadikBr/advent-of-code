package com.adventofcode;

import java.util.logging.Logger;

public class AdventOfCode {

    public static final Logger LOGGER = Logger.getLogger(
        AdventOfCode.class.getName()
    );

    public static void main(String[] args) throws ReflectiveOperationException {
        if (args.length == 1) {
            if (args[0].equals("--usage")) {
                System.out.println(
                    "Usage -> java AdventOfCode.java <year> <day> <part> <input-file>"
                );
                return;
            }
        }

        LOGGER.info("====== Advent Of Code ======");

        final var year = args[0];
        final var day = args[1];
        final var part = args[2];
        final var inputFile = args[3];

        final var partClassName = switch (part) {
            case "1" -> "FirstPart";
            case "2" -> "SecondPart";
            default -> throw new IllegalArgumentException(
                "Part must be 1 or 2, got: " + part
            );
        };

        final var className =
            "com.adventofcode.v" + year + ".day" + day + "." + partClassName;
        final var methodArgument = "v" + year + "/day" + day + "/" + inputFile;

        final var getSolution = Class.forName(className).getMethod(
            "getSolution",
            String.class
        );
        // getSolution returns int, long or Long depending on the day
        final var solution = (
            (Number) getSolution.invoke(null, methodArgument)
        ).longValue();

        System.out.println("Solution: " + solution);
    }
}
