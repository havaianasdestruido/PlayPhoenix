package libcore.io;

/**
 * PHASE 01 compile-only stub (never packaged; see PROVENANCE.md).
 *
 * <p>Signature-only declarations for the two poke methods referenced by the
 * in-tree protobuf {@code UnsafeUtil} Android memory accessors. The real
 * runtime implementation is provided by Android's libcore.
 */
public final class Memory {
    private Memory() {
    }

    public static void pokeByte(long address, byte value) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: libcore.io.Memory.pokeByte is a compile-only stub");
    }

    public static void pokeByteArray(long address, byte[] src, int srcOffset, int length) {
        throw new UnsupportedOperationException(
                "PHASE01_STUB: libcore.io.Memory.pokeByteArray is a compile-only stub");
    }
}
