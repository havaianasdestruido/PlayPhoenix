package com.google.android.libraries.bind.util;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes.dex */
public class ParcelUtil {
    public static void writeObjectToParcel(Object object, Parcel out, int flags) {
        boolean z = object instanceof Parcelable;
        out.writeByte(z ? (byte) 1 : (byte) 0);
        if (z) {
            out.writeParcelable((Parcelable) object, flags);
        } else {
            out.writeSerializable((Serializable) object);
        }
    }

    public static Object readObjectFromParcel(Parcel in, ClassLoader loader) {
        if (in.readByte() == 1) {
            return in.readParcelable(loader);
        }
        return in.readSerializable();
    }
}
