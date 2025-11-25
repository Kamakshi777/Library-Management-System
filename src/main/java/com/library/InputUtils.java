package com.library;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
public class InputUtils {
    private static final Logger logger = LoggerFactory.getLogger(InputUtils.class);
 
    private InputUtils() {} 
    public static String readString(Scanner scanner, String prompt, boolean allowBlank) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!allowBlank && input.isBlank()) {
                System.out.println("Input cannot be empty. Please try again.");
                continue;
            }
            return input;
        }
    }
 
    public static int readInt(Scanner scanner, String prompt, boolean allowBlank, int defaultValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (allowBlank && input.isBlank()) {
                return defaultValue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                logger.warn("Invalid number format: {}", input);
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}