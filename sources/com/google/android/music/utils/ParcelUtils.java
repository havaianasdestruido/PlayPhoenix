package com.google.android.music.utils;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ParcelUtils {
    private static final Map<String, Constructor<?>> sConstructors = new HashMap();

    private ParcelUtils() {
    }

    public static void prepareParcel(Parcel dest, Class<? extends Parcelable> clazz) {
        dest.writeString(clazz.getName());
    }

    public static <T extends Parcelable> T restoreFromParcel(Parcel src) {
        Object obj = null;
        String readString = src.readString();
        Constructor<?> constructor = sConstructors.get(readString);
        if (constructor == null) {
            try {
                try {
                    constructor = Class.forName(readString).getDeclaredConstructor(Parcel.class);
                    constructor.setAccessible(true);
                    sConstructors.put(readString, constructor);
                } catch (NoSuchMethodException e) {
                    String valueOf = String.valueOf(obj);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 64);
                    sb.append("Could not find constructor taking one Parcel argument for class ");
                    sb.append(valueOf);
                    throw new RuntimeException(sb.toString(), e);
                }
            } catch (ClassNotFoundException e2) {
                String valueOf2 = String.valueOf(readString);
                throw new RuntimeException(valueOf2.length() != 0 ? "Could not find class read from parcel: ".concat(valueOf2) : new String("Could not find class read from parcel: "), e2);
            }
        }
        try {
            return (T) constructor.newInstance(src);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Exception instantiating result object", e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Exception instantiating result object", e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("Exception instantiating result object", e5);
        }
    }

    public static <T extends Parcelable> byte[] convertParcelableToBytes(T parcelable) {
        Parcel obtain = Parcel.obtain();
        obtain.writeParcelable(parcelable, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static <T extends Parcelable> T convertBytesToParcelable(byte[] bytes) {
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bytes, 0, bytes.length);
        obtain.setDataPosition(0);
        try {
            return (T) obtain.readParcelable(ParcelUtils.class.getClassLoader());
        } finally {
            obtain.recycle();
        }
    }

    public static void writeBoolean(Parcel in, boolean value) {
        in.writeInt(value ? 1 : 0);
    }

    public static boolean readBoolean(Parcel in) {
        return in.readInt() == 1;
    }
}
