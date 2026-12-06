package com.google.android.gms.common.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class zzaa {

    /* loaded from: classes.dex */
    public static final class zza {
        private final Object zzYo;
        private final List<String> zzaSx;

        private zza(Object obj) {
            this.zzYo = zzac.zzC(obj);
            this.zzaSx = new ArrayList();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.zzYo.getClass().getSimpleName());
            sb.append('{');
            int size = this.zzaSx.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.zzaSx.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }

        public zza zzh(String str, Object obj) {
            List<String> list = this.zzaSx;
            String str2 = (String) zzac.zzC(str);
            String valueOf = String.valueOf(String.valueOf(obj));
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(valueOf).length());
            sb.append(str2);
            sb.append("=");
            sb.append(valueOf);
            list.add(sb.toString());
            return this;
        }
    }

    public static boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static zza zzB(Object obj) {
        return new zza(obj);
    }
}
