package com.google.android.gms.common.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class Objects {

    /* loaded from: classes.dex */
    public final class ToStringHelper {
        private final List<String> mFieldStrings;
        private final Object mInstance;

        private ToStringHelper(Object obj) {
            this.mInstance = Preconditions.checkNotNull(obj);
            this.mFieldStrings = new ArrayList();
        }

        public ToStringHelper add(String str, Object obj) {
            List<String> list = this.mFieldStrings;
            String str2 = (String) Preconditions.checkNotNull(str);
            String valueOf = String.valueOf(obj);
            list.add(new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(valueOf).length()).append(str2).append("=").append(valueOf).toString());
            return this;
        }

        public String toString() {
            StringBuilder append = new StringBuilder(100).append(this.mInstance.getClass().getSimpleName()).append('{');
            int size = this.mFieldStrings.size();
            for (int i = 0; i < size; i++) {
                append.append(this.mFieldStrings.get(i));
                if (i < size - 1) {
                    append.append(", ");
                }
            }
            return append.append('}').toString();
        }
    }

    public static boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj);
    }
}
