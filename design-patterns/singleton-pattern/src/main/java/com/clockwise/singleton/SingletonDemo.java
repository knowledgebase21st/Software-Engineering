package com.clockwise.singleton;

import com.clockwise.singleton.eager.EagerSingleton;
import com.clockwise.singleton.lazy.LazySingleton;
import com.clockwise.singleton.synchronizedaccess.SynchronizedSingleton;
import com.clockwise.singleton.doublechecked.DoubleCheckedSingleton;
import com.clockwise.singleton.billpugh.BillPughSingleton;
import com.clockwise.singleton.enumsingleton.EnumSingleton;

/**
 * Runs a simple sequential demonstration of all Singleton implementations.
 * Each comparison checks whether two accessor calls return the same reference.
 *
 * @author Sanjay Ghosh
 * @version 1.0
 * @since 17
 */
public class SingletonDemo {
    /**
     * Application entry point.
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Eager: " +
                (EagerSingleton.getInstance() == EagerSingleton.getInstance()));
        System.out.println("Lazy (not thread-safe): " +
                (LazySingleton.getInstance() == LazySingleton.getInstance()));
        System.out.println("Synchronized accessor: " +
                (SynchronizedSingleton.getInstance() == SynchronizedSingleton.getInstance()));
        System.out.println("Double-checked locking: " +
                (DoubleCheckedSingleton.getInstance() == DoubleCheckedSingleton.getInstance()));
        System.out.println("Bill Pugh holder: " +
                (BillPughSingleton.getInstance() == BillPughSingleton.getInstance()));
        System.out.println("Enum: " +
                (EnumSingleton.INSTANCE == EnumSingleton.INSTANCE));

        EnumSingleton.INSTANCE.performOperation();
    }
}
