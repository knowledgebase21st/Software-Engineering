package com.clockwise.singleton.enumsingleton;

/**
 * Demonstrates the enum-based Singleton implementation.
 *
 * <p>The Java runtime creates each enum constant once per enum class and
 * provides serialization behavior that preserves enum constant identity.</p>
 *
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */
public enum EnumSingleton {
    /** The single enum constant representing this Singleton. */
    INSTANCE;

    /** Demonstrates an operation exposed by the Singleton. */
    public void performOperation() {
        System.out.println("Enum Singleton operation executed.");
    }
}
