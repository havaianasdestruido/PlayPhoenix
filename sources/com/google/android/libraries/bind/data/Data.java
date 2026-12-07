package com.google.android.libraries.bind.data;

import android.content.Context;
import android.util.SparseArray;
import com.google.android.libraries.bind.util.Util;
import com.google.common.base.Objects;

/* loaded from: classes.dex */
public final class Data {
    private boolean frozen;
    private boolean hasScopes;
    private final boolean isPlaceholder;
    private final SparseArray<Object> values;
    private final ViewBindingManager<?> viewBindingManager;

    /* loaded from: classes.dex */
    public static final class Key<V> {
        public final int key;

        private Key(int key) {
            this.key = key;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Key) && this.key == ((Key) obj).key);
        }

        public int hashCode() {
            return this.key;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    /* loaded from: classes.dex */
    public static final class Scope {
        private Data data = null;
    }

    public static <V> Key<V> key(int key) {
        return new Key<>(key);
    }

    public Data() {
        this(8);
    }

    public Data(int size) {
        this(new SparseArray(size), null, false, false);
    }

    public Data(Data from) {
        this(from.values.clone(), from.viewBindingManager, from.hasScopes, from.isPlaceholder);
        Util.checkPrecondition(!from.isPlaceholder, "Placeholder Data cannot be copied.");
        this.frozen = false;
    }

    private Data(SparseArray<Object> values, ViewBindingManager<?> viewBindingManager, boolean hasScopes, boolean isPlaceholder) {
        this.values = values;
        this.hasScopes = hasScopes;
        this.viewBindingManager = viewBindingManager;
        this.isPlaceholder = isPlaceholder;
    }

    public boolean isPlaceholder() {
        return this.isPlaceholder;
    }

    public Data copy() {
        return new Data(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBindingManager<?> viewBinder() {
        return this.viewBindingManager;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof Data) {
            ViewBindingManager<?> viewBindingManager = this.viewBindingManager;
            if (viewBindingManager != null) {
                Data data = (Data) object;
                return Objects.equal(viewBindingManager, data.viewBindingManager) && this.values.equals(data.values);
            }
            return this.values.equals(((Data) object).values);
        }
        return false;
    }

    public int hashCode() {
        ViewBindingManager<?> viewBindingManager = this.viewBindingManager;
        return viewBindingManager == null ? this.values.hashCode() : Objects.hashCode(viewBindingManager, this.values);
    }

    @Deprecated
    public boolean equalsField(Data other, int key) {
        Object obj = get(key);
        Object obj2 = other.get(key);
        if ((obj instanceof ContextDependentProperty) || (obj2 instanceof ContextDependentProperty)) {
            throw new UnsupportedOperationException("Cannot use ContextDependentProperty for equality");
        }
        return Util.objectsEqual(obj, obj2);
    }

    public void freeze() {
        this.frozen = true;
    }

    @Deprecated
    public boolean containsKey(int key) {
        return this.values.get(key) != null;
    }

    public <V> boolean containsKey(Key<V> key) {
        return containsKey(key.key);
    }

    public Data getScope(int id) {
        if (this.hasScopes) {
            Object obj = this.values.get(id);
            if (obj instanceof Scope) {
                return ((Scope) obj).data;
            }
            return null;
        }
        return null;
    }

    @Deprecated
    public <V> V get(int key, Context context) {
        V v = (V) this.values.get(key);
        if (v instanceof Scope) {
            return null;
        }
        if (v instanceof DataProperty) {
            return (V) ((DataProperty) v).apply(this);
        }
        if (v instanceof ContextDependentProperty) {
            Util.checkPrecondition(context != null);
            return (V) ((ContextDependentProperty) v).apply(context, this);
        }
        return v;
    }

    @Deprecated
    public <V> V get(int key) {
        return (V) get(key, (Context) null);
    }

    @Deprecated
    public <V> V get(Key<V> key) {
        return (V) get(key.key, (Context) null);
    }

    public <V> V get(Key<V> key, Context context) {
        return (V) get(key.key, context);
    }

    @Deprecated
    public String getAsString(int key, Context context) {
        Object obj = get(key, context);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    @Deprecated
    public Integer getAsInteger(int key, Context context) {
        Object obj = get(key, context);
        if (obj != null) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        return null;
    }

    @Deprecated
    public <V extends Number> Integer getAsInteger(Key<V> key) {
        return getAsInteger(key.key, (Context) null);
    }

    public <V extends Number> Integer getAsInteger(Key<V> key, Context context) {
        return getAsInteger(key.key, context);
    }

    public static String keyName(int key) {
        return Util.getResourceName(key);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isDataEqual(Data oldData, Data newData, int[]... optEqualityFields) {
        if (optEqualityFields == null || optEqualityFields.length == 0) {
            return oldData.equals(newData);
        }
        if (Objects.equal(oldData.viewBindingManager, newData.viewBindingManager)) {
            for (int[] iArr : optEqualityFields) {
                if (iArr == null) {
                    return oldData.equals(newData);
                }
                for (int i : iArr) {
                    if (!oldData.equalsField(newData, i)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public String toString() {
        if (this.values.size() == 0) {
            return "Data is empty";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.values.size(); i++) {
            int keyAt = this.values.keyAt(i);
            Object valueAt = this.values.valueAt(i);
            if (sb.length() > 0) {
                sb.append(" ");
            }
            String keyName = keyName(keyAt);
            String valueOf = String.valueOf(valueAt);
            StringBuilder sb2 = new StringBuilder(String.valueOf(keyName).length() + 1 + String.valueOf(valueOf).length());
            sb2.append(keyName);
            sb2.append("=");
            sb2.append(valueOf);
            sb.append(sb2.toString());
        }
        return sb.toString();
    }
}
