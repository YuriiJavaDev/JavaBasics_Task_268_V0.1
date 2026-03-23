package com.yurii.pavlenko;

/**
 * Entry point for testing independent spell activation.
 */
public class SpellbookApp {

    public static void main(String[] args) {
        // Instantiate the static nested class directly.
        // No 'new Spellbook()' call is needed.
        Spellbook.BasicCharm charm = new Spellbook.BasicCharm();

        // Invoke the method.
        charm.castSpell();
    }
}