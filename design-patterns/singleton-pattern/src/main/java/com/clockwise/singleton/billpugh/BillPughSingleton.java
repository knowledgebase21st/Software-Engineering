package com.clockwise.singleton.billpugh;
/**
 * Demonstrates the initialization-on-demand holder idiom for lazy, thread-safe Singleton creation.
 *
 * <p>Part of the Singleton Design Pattern examples published by Clockwise Knowledge.</p>
 *
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */

public final class BillPughSingleton {
    /** Private constructor prevents ordinary external instantiation. */
    private BillPughSingleton() { }

    /** Nested holder is initialized only when first actively used. */
    private static class Holder {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    /**
     * Returns the Singleton instance. JVM class initialization guarantees
     * thread-safe initialization of the Holder class.
     *
     * @return the shared BillPughSingleton instance
     */
    public static BillPughSingleton getInstance() {
        return Holder.INSTANCE;
    }
}
