package sun.misc;

import java.lang.reflect.Field;

/**
 * PHASE 01 compile-only stub (never packaged; see PROVENANCE.md).
 *
 * <p>Signature-only declarations covering the surface referenced by the
 * in-tree Guava {@code AbstractFuture} and protobuf {@code UnsafeUtil}
 * classes. The real runtime implementation is provided by the Android
 * platform ({@code jdk.unsupported} / ART). Method bodies always throw;
 * this class must never be loaded on a device.
 */
public final class Unsafe {
    private Unsafe() {
    }

    public static Unsafe getUnsafe() {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public long objectFieldOffset(Field field) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public Object allocateInstance(Class<?> clazz) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public int arrayBaseOffset(Class<?> clazz) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public int arrayIndexScale(Class<?> clazz) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public boolean compareAndSwapObject(Object o, long offset, Object expect, Object update) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public boolean compareAndSwapInt(Object o, long offset, int expect, int update) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public boolean compareAndSwapLong(Object o, long offset, long expect, long update) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void copyMemory(Object srcBase, long srcOffset, Object destBase, long destOffset, long bytes) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void copyMemory(long src, long dest, long bytes) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public byte getByte(long address) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public byte getByte(Object o, long offset) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putByte(long address, byte value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putByte(Object o, long offset, byte value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public boolean getBoolean(long address) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public boolean getBoolean(Object o, long offset) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putBoolean(long address, boolean value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putBoolean(Object o, long offset, boolean value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public int getInt(long address) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public int getInt(Object o, long offset) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putInt(long address, int value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putInt(Object o, long offset, int value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public long getLong(long address) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public long getLong(Object o, long offset) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putLong(long address, long value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putLong(Object o, long offset, long value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public float getFloat(long address) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public float getFloat(Object o, long offset) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putFloat(long address, float value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putFloat(Object o, long offset, float value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public double getDouble(long address) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public double getDouble(Object o, long offset) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putDouble(long address, double value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putDouble(Object o, long offset, double value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public Object getObject(long address) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public Object getObject(Object o, long offset) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putObject(long address, Object value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }

    public void putObject(Object o, long offset, Object value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: sun.misc.Unsafe is a compile-only stub");
    }
}
