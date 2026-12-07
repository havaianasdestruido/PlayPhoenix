package sun.misc;

import java.lang.reflect.Field;

/**
 * Compile-only stub for {@code sun.misc.Unsafe}, which is absent from Android's public
 * {@code android.jar} bootclasspath when compiling with AGP.
 * Used by in-tree {@code com.google.protobuf.{UnsafeUtil,MessageSchema}} and
 * {@code com.google.common.util.concurrent.AbstractFuture}. Never packaged into the APK;
 * at runtime these callers check availability reflectively and fall back when restricted.
 */
public final class Unsafe {
    private Unsafe() {}

    public static Unsafe getUnsafe() {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public Object allocateInstance(Class<?> cls) throws InstantiationException {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public int arrayBaseOffset(Class<?> arrayClass) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public int arrayIndexScale(Class<?> arrayClass) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public long objectFieldOffset(Field field) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public boolean compareAndSwapObject(Object o, long offset, Object expected, Object x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void copyMemory(
            Object srcBase, long srcOffset, Object destBase, long destOffset, long bytes) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void copyMemory(long srcAddress, long destAddress, long bytes) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public boolean getBoolean(Object o, long offset) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putBoolean(Object o, long offset, boolean x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public byte getByte(long address) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putByte(long address, byte x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public byte getByte(Object o, long offset) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putByte(Object o, long offset, byte x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public int getInt(Object o, long offset) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putInt(Object o, long offset, int x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public long getLong(Object o, long offset) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putLong(Object o, long offset, long x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public float getFloat(Object o, long offset) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putFloat(Object o, long offset, float x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public double getDouble(Object o, long offset) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putDouble(Object o, long offset, double x) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public Object getObject(Object o, long offset) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public void putObject(Object o, long offset, Object x) {
        throw new UnsupportedOperationException("compile-only stub");
    }
}
