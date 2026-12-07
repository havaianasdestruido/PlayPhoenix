package com.google.android.libraries.flowlayoutmanager;

import android.content.res.TypedArray;
import android.os.Looper;
import android.util.TypedValue;

/* loaded from: classes.dex */
public final class Compound {
    private static final TypedValue sTypedValue = new TypedValue();
    private static final ThreadLocal<TypedValue> sThreadLocalTypedValue = new ThreadLocal<>();

    public static boolean isCompoundInt(int compound) {
        int i = compound & (-16777216);
        if (i == -16777216 || i == 0) {
            return true;
        }
        return false;
    }

    public static boolean isCompoundFloat(int compound) {
        int i = compound & (-16777216);
        if (i == Integer.MIN_VALUE || i == -16777216 || i == 0 || i == 2130706432) {
            return false;
        }
        return true;
    }

    public static int floatLengthToCompound(float length) {
        if (length == 0.0f) {
            return 0;
        }
        int floatToIntBits = Float.floatToIntBits(length);
        if (isCompoundFloat(floatToIntBits)) {
            return floatToIntBits;
        }
        StringBuilder sb = new StringBuilder(48);
        sb.append("Float length ");
        sb.append(length);
        sb.append(" out of range or NaN");
        throw new IllegalArgumentException(sb.toString());
    }

    public static int getCompound(TypedArray typedArray, String attrName, int index, boolean isSize) {
        boolean r2 = false;
        TypedValue typedValue;
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            typedValue = sTypedValue;
        } else {
            typedValue = sThreadLocalTypedValue.get();
            if (typedValue == null) {
                typedValue = new TypedValue();
                sThreadLocalTypedValue.set(typedValue);
            }
        }
        if (!typedArray.getValue(index, typedValue)) {
            String positionDescription = typedArray.getPositionDescription();
            StringBuilder sb = new StringBuilder(String.valueOf(positionDescription).length() + 10 + String.valueOf(attrName).length());
            sb.append(positionDescription);
            sb.append(": missing ");
            sb.append(attrName);
            throw new IllegalArgumentException(sb.toString());
        }
        int i = typedValue.type;
        if (i == 4) {
            float f = typedValue.getFloat();
            if (isSize && f < 0.0f) {
                String positionDescription2 = typedArray.getPositionDescription();
                StringBuilder sb2 = new StringBuilder(String.valueOf(positionDescription2).length() + 55 + String.valueOf(attrName).length());
                sb2.append(positionDescription2);
                sb2.append(": negative float length not allowed for size attribute ");
                sb2.append(attrName);
                throw new IllegalArgumentException(sb2.toString());
            }
            r2 = (f != 0.0f ? Float.floatToIntBits(typedValue.getFloat()) : 0) != 0;
            if (isCompoundFloat(r2)) {
                return (r2) ? 1 : 0;
            }
            String positionDescription3 = typedArray.getPositionDescription();
            StringBuilder sb3 = new StringBuilder(String.valueOf(positionDescription3).length() + 32 + String.valueOf(attrName).length());
            sb3.append(positionDescription3);
            sb3.append(": out-of-range float length for ");
            sb3.append(attrName);
            throw new IllegalArgumentException(sb3.toString());
        } else if (i == 5) {
            float dimension = typedValue.getDimension(typedArray.getResources().getDisplayMetrics());
            if (!isSize || dimension >= 1.0f) {
                r2 = (Math.round(dimension)) != 0;
            } else if (dimension < 0.0f) {
                String positionDescription4 = typedArray.getPositionDescription();
                StringBuilder sb4 = new StringBuilder(String.valueOf(positionDescription4).length() + 55 + String.valueOf(attrName).length());
                sb4.append(positionDescription4);
                sb4.append(": negative dimen length not allowed for size attribute ");
                sb4.append(attrName);
                throw new IllegalArgumentException(sb4.toString());
            } else if (dimension != 0.0f) {
                r2 = (1) != 0;
            }
            if (r2 < -16777216 || r2 > 16777215) {
                String positionDescription5 = typedArray.getPositionDescription();
                StringBuilder sb5 = new StringBuilder(String.valueOf(positionDescription5).length() + 36 + String.valueOf(attrName).length());
                sb5.append(positionDescription5);
                sb5.append(": out-of-range dimension length for ");
                sb5.append(attrName);
                throw new IllegalArgumentException(sb5.toString());
            }
            return (r2) ? 1 : 0;
        } else if (i == 16 || i == 17) {
            int i2 = typedValue.data;
            int i3 = i2 & (-16777216);
            if (i3 == 2130706432 || (isSize && i3 == -16777216)) {
                return i2;
            }
            String positionDescription6 = typedArray.getPositionDescription();
            StringBuilder sb6 = new StringBuilder(String.valueOf(positionDescription6).length() + 37 + String.valueOf(attrName).length());
            sb6.append(positionDescription6);
            sb6.append(": invalid enum value ");
            sb6.append(i2);
            sb6.append(" for ");
            sb6.append(attrName);
            throw new IllegalArgumentException(sb6.toString());
        } else {
            String positionDescription7 = typedArray.getPositionDescription();
            String valueOf = String.valueOf(typedValue.coerceToString());
            StringBuilder sb7 = new StringBuilder(String.valueOf(positionDescription7).length() + 25 + String.valueOf(attrName).length() + String.valueOf(valueOf).length());
            sb7.append(positionDescription7);
            sb7.append(": unaccepted value for ");
            sb7.append(attrName);
            sb7.append(": ");
            sb7.append(valueOf);
            throw new IllegalArgumentException(sb7.toString());
        }
    }
}
