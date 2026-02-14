package com.yurii.pavlenko.format;

import com.yurii.pavlenko.print.ConsolePrinter;

/**
 * ResultFormatter: Prepares the final magic report.
 */
public class ResultFormatter {
    public static void showMagicLevel(int value) {
        // Formatting Layer: Preparing the output string
        String report = "Final Magic Value: " + value;

        // Deliver to printer
        ConsolePrinter.print(report);
    }
}