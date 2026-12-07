package libcore.io;

/**
 * Compile-only stub for the Android ART/Dalvik runtime class {@code libcore.io.Memory}.
 * Used exclusively by {@code com.google.protobuf.UnsafeUtil} inside {@code sources/}.
 * Never packaged into the APK; supplied by the Android runtime.
 */
public final class Memory {
    private Memory() {}

    public static void pokeByte(int address, byte value) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public static void pokeByte(long address, byte value) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public static void pokeByteArray(int address, byte[] src, int offset, int count) {
        throw new UnsupportedOperationException("compile-only stub");
    }

    public static void pokeByteArray(long address, byte[] src, int offset, int count) {
        throw new UnsupportedOperationException("compile-only stub");
    }
}
