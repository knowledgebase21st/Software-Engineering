package com.clockwise.singleton.synchronizedaccess;
/**
 * Demonstrates thread-safe lazy initialization using a synchronized accessor.
 *
 * <p>Part of the Singleton Design Pattern examples published by Clockwise Knowledge.</p>
 *
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */

public final class SynchronizedSingleton {
    /** Holds the instance after its first creation. */
    private static SynchronizedSingleton instance;

    /** Private constructor prevents ordinary external instantiation. */
    private SynchronizedSingleton() { }

    /**
     * Returns the instance, creating it if necessary.
     * Synchronization prevents concurrent initialization, but is applied
     * on every call.
     *
     * @return the shared SynchronizedSingleton instance
     */
    public static synchronized SynchronizedSingleton getInstance() {
        if (instance == null) {
            instance = new SynchronizedSingleton();
        }
        return instance;
    }
}
