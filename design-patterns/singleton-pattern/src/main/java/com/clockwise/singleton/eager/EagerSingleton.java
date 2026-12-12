package com.clockwise.singleton.eager;
/**
 * Demonstrates eager Singleton initialization. The instance is created when the class is initialized.
 *
 * <p>Part of the Singleton Design Pattern examples published by Clockwise Knowledge.</p>
 *
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */

public final class EagerSingleton {
    /** The single instance; JVM class initialization makes this initialization thread-safe. */
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    /** Private constructor prevents ordinary external instantiation. */
    private EagerSingleton() { }

    /** @return the shared EagerSingleton instance */
    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}
