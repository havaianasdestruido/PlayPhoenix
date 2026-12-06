package com.google.common.flogger;

import com.google.common.flogger.util.Checks;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MetadataKey<T> {
    private final long bloomFilterMask = createBloomFilterMaskFromSystemHashcode();
    private final boolean canRepeat;
    private final Class<? extends T> clazz;
    private final String label;

    /* loaded from: classes.dex */
    public interface KeyValueHandler {
        void handle(String str, Object obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MetadataKey(String str, Class<? extends T> cls, boolean z) {
        this.label = Checks.checkMetadataIdentifier(str);
        this.clazz = (Class) Checks.checkNotNull(cls, "class");
        this.canRepeat = z;
    }

    private long createBloomFilterMaskFromSystemHashcode() {
        int identityHashCode = System.identityHashCode(this);
        long j = 0;
        for (int i = 0; i < 5; i++) {
            j |= 1 << (identityHashCode & 63);
            identityHashCode >>>= 6;
        }
        return j;
    }

    public static <T> MetadataKey<T> single(String str, Class<? extends T> cls) {
        return new MetadataKey<>(str, cls, false);
    }

    public final boolean canRepeat() {
        return this.canRepeat;
    }

    public final T cast(Object obj) {
        return this.clazz.cast(obj);
    }

    public void emit(T t, KeyValueHandler keyValueHandler) {
        keyValueHandler.handle(getLabel(), t);
    }

    public void emitRepeated(Iterator<T> it, KeyValueHandler keyValueHandler) {
        Checks.checkState(this.canRepeat, "non repeating key");
        while (it.hasNext()) {
            emit(it.next(), keyValueHandler);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final long getBloomFilterMask() {
        return this.bloomFilterMask;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        String name = getClass().getName();
        String str = this.label;
        String name2 = this.clazz.getName();
        int length = String.valueOf(name).length();
        return new StringBuilder(length + 3 + String.valueOf(str).length() + String.valueOf(name2).length()).append(name).append("/").append(str).append("[").append(name2).append("]").toString();
    }
}
