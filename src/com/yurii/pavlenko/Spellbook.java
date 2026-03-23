package com.yurii.pavlenko;

/**
 * Represents a collection of magical knowledge.
 */
public class Spellbook {

    /**
     * Static nested class representing a fundamental charm.
     * It does not require an instance of Spellbook to be created.
     */
    public static class BasicCharm {
        /**
         * Executes the magic charm logic.
         */
        public void castSpell() {
            System.out.println("Hello from static basic charm!");
        }
    }
}