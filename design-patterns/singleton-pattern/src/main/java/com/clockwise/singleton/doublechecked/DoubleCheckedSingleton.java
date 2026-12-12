package com.clockwise.singleton.doublechecked;
/**
 * Demonstrates lazy, thread-safe initialization using double-checked locking.
 *
 * <p>Part of the Singleton Design Pattern examples published by Clockwise Knowledge.</p>
 *
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */

public final class DoubleCheckedSingleton {
    /**
     * Volatile provides visibility across threads and prevents unsafe
     * publication/reordering. It is essential to this implementation.
     */
    private static volatile DoubleCheckedSingleton instance;

    /** Private constructor prevents ordinary external instantiation. */
    private DoubleCheckedSingleton() { }

    /**
     * Returns the instance, creating it only when first needed.
     * The outer check avoids locking after initialization; the inner check
     * prevents two waiting threads from both constructing an instance.
     *
     * @return the shared DoubleCheckedSingleton instance
     */
    public static DoubleCheckedSingleton getInstance() {
        if (instance == null) {
            synchronized (DoubleCheckedSingleton.class) {
                if (instance == null) {
                    instance = new DoubleCheckedSingleton();
                }
            }
        }
        return instance;
    }
}
