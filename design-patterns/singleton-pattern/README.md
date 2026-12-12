# Singleton Design Pattern – Java Examples

**Author:** Clockwise Knowledge  
**Java:** 17  
**Build:** Maven

This project demonstrates six Singleton implementations in separate packages.

| Class | Description |
|---|---|
| `EagerSingleton` | Instance created during class initialization. |
| `LazySingleton` | Lazy initialization; intentionally not thread-safe. |
| `SynchronizedSingleton` | Thread-safe lazy initialization using a synchronized accessor. |
| `DoubleCheckedSingleton` | Lazy initialization using `volatile` and double-checked locking. |
| `BillPughSingleton` | Initialization-on-demand holder idiom. |
| `EnumSingleton` | Enum-based Singleton. |

Build with `mvn clean package`.

Run with:
`mvn -q exec:java -Dexec.mainClass="com.clockwise.singleton.SingletonDemo" -Dexec.classpathScope=compile`

Note: Thread-safe instance creation does not automatically make mutable Singleton state thread-safe.
A Java Singleton is generally scoped to a class loader, not an entire distributed system.
