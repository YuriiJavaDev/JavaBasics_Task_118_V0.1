package com.yurii.pavlenko.logic;

import com.yurii.pavlenko.init.MagicalContainer;
import com.yurii.pavlenko.format.ResultFormatter;

/**
 * MagicService: Handles the logic of enchantment and verification.
 */
public class MagicService {
    /**
     * Attempts to modify and reassign the container.
     * @param container The reference to the original object.
     */
    public static void attemptToEnchantContainer(MagicalContainer container) {
        // Modify the internal state of the original object
        container.magicValue = 99;

        // Reassign the local reference to a new object
        // This does NOT affect the original reference in the caller
        container = new MagicalContainer();
        container.magicValue = 42;
    }

    /**
     * Orchestrates the verification and output.
     */
    public static void verifyEnchantment(MagicalContainer chest) {
        ResultFormatter.showMagicLevel(chest.magicValue);
    }
}