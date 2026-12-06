package com.google.common.flogger.backend;

import com.google.common.flogger.MetadataKey;

/* loaded from: classes2.dex */
public abstract class Metadata {
    public abstract <T> T findValue(MetadataKey<T> key);

    public abstract MetadataKey<?> getKey(int n);

    public abstract Object getValue(int n);

    public abstract int size();

    public static Metadata empty() {
        return Empty.INSTANCE;
    }

    /* loaded from: classes2.dex */
    private static final class Empty extends Metadata {
        static final Empty INSTANCE = new Empty();

        private Empty() {
        }

        @Override // com.google.common.flogger.backend.Metadata
        public int size() {
            return 0;
        }

        @Override // com.google.common.flogger.backend.Metadata
        public MetadataKey<?> getKey(int n) {
            throw new IndexOutOfBoundsException("cannot read from empty metadata");
        }

        @Override // com.google.common.flogger.backend.Metadata
        public Object getValue(int n) {
            throw new IndexOutOfBoundsException("cannot read from empty metadata");
        }

        @Override // com.google.common.flogger.backend.Metadata
        public <T> T findValue(MetadataKey<T> key) {
            return null;
        }
    }
}
