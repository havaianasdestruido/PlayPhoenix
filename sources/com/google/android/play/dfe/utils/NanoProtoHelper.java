package com.google.android.play.dfe.utils;

import com.google.protobuf.nano.MessageNano;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class NanoProtoHelper {
    private static final Map<Class<?>, Field> sFieldCache = new HashMap();

    public static <X extends MessageNano, Y extends MessageNano> Y getParsedResponseFromWrapper(X wrapper, Class<X> wrapperClass, Class<Y> responseClass) {
        try {
            return (Y) findField(wrapperClass, responseClass).get(wrapper);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static Field findField(Class<?> outerClass, Class<?> innerClass) {
        Field[] fields;
        Field field = sFieldCache.get(innerClass);
        if (field != null) {
            return field;
        }
        for (Field field2 : outerClass.getFields()) {
            if (field2.getType().equals(innerClass) && Modifier.isPublic(field2.getModifiers())) {
                sFieldCache.put(innerClass, field2);
                return field2;
            }
        }
        String valueOf = String.valueOf(innerClass);
        String valueOf2 = String.valueOf(outerClass);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17 + String.valueOf(valueOf2).length());
        sb.append("No field for ");
        sb.append(valueOf);
        sb.append(" in ");
        sb.append(valueOf2);
        throw new IllegalArgumentException(sb.toString());
    }
}
