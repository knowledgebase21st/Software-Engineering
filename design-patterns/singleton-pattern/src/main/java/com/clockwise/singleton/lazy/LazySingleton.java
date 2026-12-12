package com.clockwise.singleton.lazy;
/**
 * Demonstrates basic lazy Singleton initialization. This implementation is intentionally not thread-safe.
 *
 * <p>Part of the Singleton Design Pattern examples published by Clockwise Knowledge.</p>
 *
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */

public final class LazySingleton {
    /** Holds the instance after its first creation. */
    private static LazySingleton instance;

    /** Private constructor prevents ordinary external instantiation. */
    private LazySingleton() { }

    /**
     * Creates the instance on first access.
     * Warning: concurrent callers may create multiple instances. This version
     * is for learning only and should not be used for concurrent production code.
     *
     * @return the lazily created instance
     */
    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}
