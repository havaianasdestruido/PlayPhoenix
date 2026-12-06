package com.google.android.libraries.flowlayoutmanager;

import android.content.res.TypedArray;
import android.os.Looper;
import android.util.TypedValue;

/* loaded from: classes.dex */
public final class Compound {
    private static final TypedValue sTypedValue = new TypedValue();
    private static final ThreadLocal<TypedValue> sThreadLocalTypedValue = new ThreadLocal<>();

    public static int floatLengthToCompound(float f) {
        if (f == 0.0f) {
            return 0;
        }
        int floatToIntBits = Float.floatToIntBits(f);
        if (isCompoundFloat(floatToIntBits)) {
            return floatToIntBits;
        }
        throw new IllegalArgumentException(new StringBuilder(48).append("Float length ").append(f).append(" out of range or NaN").toString());
    }

    public static int getCompound(TypedArray typedArray, String str, int i, boolean z) {
        TypedValue typedValue;
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            typedValue = sTypedValue;
        } else {
            ThreadLocal<TypedValue> threadLocal = sThreadLocalTypedValue;
            TypedValue typedValue2 = threadLocal.get();
            if (typedValue2 == null) {
                typedValue2 = new TypedValue();
                threadLocal.set(typedValue2);
            }
            typedValue = typedValue2;
        }
        if (!typedArray.getValue(i, typedValue)) {
            String positionDescription = typedArray.getPositionDescription();
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(positionDescription).length() + 10 + String.valueOf(str).length()).append(positionDescription).append(": missing ").append(str).toString());
        }
        switch (typedValue.type) {
            case 4:
                float f = typedValue.getFloat();
                if (z && f < 0.0f) {
                    String positionDescription2 = typedArray.getPositionDescription();
                    throw new IllegalArgumentException(new StringBuilder(String.valueOf(positionDescription2).length() + 55 + String.valueOf(str).length()).append(positionDescription2).append(": negative float length not allowed for size attribute ").append(str).toString());
                }
                r1 = f != 0.0f ? Float.floatToIntBits(typedValue.getFloat()) : 0;
                if (isCompoundFloat(r1)) {
                    return r1;
                }
                String positionDescription3 = typedArray.getPositionDescription();
                throw new IllegalArgumentException(new StringBuilder(String.valueOf(positionDescription3).length() + 32 + String.valueOf(str).length()).append(positionDescription3).append(": out-of-range float length for ").append(str).toString());
            case 5:
                float dimension = typedValue.getDimension(typedArray.getResources().getDisplayMetrics());
                if (!z || dimension >= 1.0f) {
                    r1 = Math.round(dimension);
                } else if (dimension < 0.0f) {
                    String positionDescription4 = typedArray.getPositionDescription();
                    throw new IllegalArgumentException(new StringBuilder(String.valueOf(positionDescription4).length() + 55 + String.valueOf(str).length()).append(positionDescription4).append(": negative dimen length not allowed for size attribute ").append(str).toString());
                } else if (dimension != 0.0f) {
                    r1 = 1;
                }
                if (r1 < -16777216 || r1 > 16777215) {
                    String positionDescription5 = typedArray.getPositionDescription();
                    throw new IllegalArgumentException(new StringBuilder(String.valueOf(positionDescription5).length() + 36 + String.valueOf(str).length()).append(positionDescription5).append(": out-of-range dimension length for ").append(str).toString());
                }
                return r1;
            case 16:
            case 17:
                int i2 = typedValue.data;
                int i3 = i2 & (-16777216);
                if (i3 == 2130706432 || (z && i3 == -16777216)) {
                    return i2;
                }
                String positionDescription6 = typedArray.getPositionDescription();
                throw new IllegalArgumentException(new StringBuilder(String.valueOf(positionDescription6).length() + 37 + String.valueOf(str).length()).append(positionDescription6).append(": invalid enum value ").append(i2).append(" for ").append(str).toString());
            default:
                String positionDescription7 = typedArray.getPositionDescription();
                String valueOf = String.valueOf(typedValue.coerceToString());
                throw new IllegalArgumentException(new StringBuilder(String.valueOf(positionDescription7).length() + 25 + String.valueOf(str).length() + String.valueOf(valueOf).length()).append(positionDescription7).append(": unaccepted value for ").append(str).append(": ").append(valueOf).toString());
        }
    }

    public static boolean isCompoundFloat(int i) {
        switch (i & (-16777216)) {
            case Integer.MIN_VALUE:
            case -16777216:
            case 0:
            case 2130706432:
                return false;
            default:
                return true;
        }
    }

    public static boolean isCompoundInt(int i) {
        switch (i & (-16777216)) {
            case -16777216:
            case 0:
                return true;
            default:
                return false;
        }
    }
}
