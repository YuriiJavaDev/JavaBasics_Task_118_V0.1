package com.yurii.pavlenko.runner;

import com.yurii.pavlenko.init.MagicalContainer;
import com.yurii.pavlenko.logic.MagicService;

/**
 * MagicApp: Main entry point for the enchantment simulation.
 */
public class MagicApp {
    public static void main(String[] args) {
        // Create the original treasure chest
        MagicalContainer myTreasureChest = new MagicalContainer();
        myTreasureChest.magicValue = 15;

        // Pass the chest to the enchantment service
        MagicService.attemptToEnchantContainer(myTreasureChest);

        // Output the final state - orchestrated via logic layer
        MagicService.verifyEnchantment(myTreasureChest);
    }
}