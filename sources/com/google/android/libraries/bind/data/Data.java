package com.google.android.libraries.bind.data;

import android.content.Context;

/* loaded from: classes.dex */
public final class Data {

    /* loaded from: classes.dex */
    public final class Key<V> {
        public final int key;

        private Key(int i) {
            this.key = i;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Key) && this.key == ((Key) obj).key);
        }

        public int hashCode() {
            return this.key;
        }
    }

    public static <V> Key<V> key(int i) {
        return new Key<>(i);
    }

    @Deprecated
    public boolean containsKey(int i) {
        throw null;
    }

    public <V> boolean containsKey(Key<V> key) {
        throw null;
    }

    public boolean equals(Object obj) {
        throw null;
    }

    @Deprecated
    public <V> V get(int i) {
        throw null;
    }

    @Deprecated
    public <V> V get(int i, Context context) {
        throw null;
    }

    @Deprecated
    public <V> V get(Key<V> key) {
        throw null;
    }

    public <V> V get(Key<V> key, Context context) {
        throw null;
    }

    @Deprecated
    public <V extends Number> Integer getAsInteger(Key<V> key) {
        throw null;
    }

    public <V extends Number> Integer getAsInteger(Key<V> key, Context context) {
        throw null;
    }

    @Deprecated
    public String getAsString(int i, Context context) {
        throw null;
    }

    public Data getScope(int i) {
        throw null;
    }

    public int hashCode() {
        throw null;
    }

    public boolean isPlaceholder() {
        throw null;
    }

    public String toString() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBindingManager<?> viewBinder() {
        throw null;
    }
}
