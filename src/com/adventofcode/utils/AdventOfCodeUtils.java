package com.adventofcode.utils;

import java.util.Scanner;

public class AdventOfCodeUtils {

	public static String readFile(String filePath) {
		var fullPath = "/com/adventofcode/" + filePath;
		var is = AdventOfCodeUtils.class.getResourceAsStream(fullPath);

		String fileData = "";

		if (is != null) {
			try (Scanner reader = new Scanner(is)) {

				while (reader.hasNextLine()) {
					String data = reader.nextLine();
					fileData += data + "\n";
				}

			}

		} else {
			System.out.println("Resource not found on classpath: " + fullPath);
		}

		return fileData.trim();
	}

}
