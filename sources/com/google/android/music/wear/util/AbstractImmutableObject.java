package com.google.android.music.wear.util;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;

/* loaded from: classes2.dex */
public abstract class AbstractImmutableObject {

    /* loaded from: classes2.dex */
    public interface DescriptionReceiver {
        DescriptionReceiver add(String fieldName, Object value);
    }

    protected abstract void describe(DescriptionReceiver receiver);

    public final String toString() {
        ToStringHelper toStringHelper = new ToStringHelper(getClass().getSimpleName());
        describe(toStringHelper);
        toStringHelper.stringBuilder.append(")");
        return toStringHelper.stringBuilder.toString();
    }

    public final boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AbstractImmutableObject) {
            AbstractImmutableObject abstractImmutableObject = (AbstractImmutableObject) o;
            if (abstractImmutableObject.getClass().equals(getClass())) {
                EqualsHelper equalsHelper = new EqualsHelper();
                describe(equalsHelper);
                equalsHelper.stageOne = false;
                abstractImmutableObject.describe(equalsHelper);
                Preconditions.checkState(equalsHelper.objects.isEmpty(), "two objects with same class name should have same number of fields");
                return equalsHelper.equal;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        Hasher hasher = new Hasher();
        describe(hasher);
        return hasher.hash;
    }

    /* loaded from: classes2.dex */
    private static final class EqualsHelper implements DescriptionReceiver {
        private boolean equal;
        private final ArrayDeque<Object> objects;
        private boolean stageOne;

        private EqualsHelper() {
            this.objects = new ArrayDeque<>();
            this.stageOne = true;
            this.equal = true;
        }

        @Override // com.google.android.music.wear.util.AbstractImmutableObject.DescriptionReceiver
        public EqualsHelper add(String fieldName, Object value) {
            if (this.stageOne) {
                this.objects.add(value);
            } else if (!Objects.equal(this.objects.pop(), value)) {
                this.equal = false;
            }
            return this;
        }
    }

    /* loaded from: classes2.dex */
    private static final class Hasher implements DescriptionReceiver {
        private int hash;

        private Hasher() {
            this.hash = 1;
        }

        @Override // com.google.android.music.wear.util.AbstractImmutableObject.DescriptionReceiver
        public Hasher add(String fieldName, Object value) {
            this.hash = (this.hash * 31) + value.hashCode();
            return this;
        }
    }

    /* loaded from: classes2.dex */
    private static final class ToStringHelper implements DescriptionReceiver {
        private boolean firstField;
        private final StringBuilder stringBuilder;

        public ToStringHelper(String className) {
            StringBuilder sb = new StringBuilder();
            this.stringBuilder = sb;
            this.firstField = true;
            sb.append(className);
            sb.append("(");
        }

        @Override // com.google.android.music.wear.util.AbstractImmutableObject.DescriptionReceiver
        public ToStringHelper add(String fieldName, Object value) {
            Preconditions.checkNotNull(fieldName, "field name");
            if (value == null) {
                String valueOf = String.valueOf(fieldName);
                Preconditions.checkNotNull(value, valueOf.length() != 0 ? "value for field ".concat(valueOf) : new String("value for field "));
            }
            if (!this.firstField) {
                this.stringBuilder.append(", ");
            }
            this.firstField = false;
            StringBuilder sb = this.stringBuilder;
            sb.append(fieldName);
            sb.append(":");
            sb.append(value);
            return this;
        }
    }
}
