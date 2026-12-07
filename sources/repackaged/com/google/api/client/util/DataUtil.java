package repackaged.com.google.api.client.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class DataUtil {
    public static Map<String, Object> mapOf(final Object data) {
        if (data == null) {
            return Collections.emptyMap();
        }
        if (data instanceof Map) {
            return (Map) data;
        }
        return new ReflectionMap(data);
    }

    public static <T> T clone(final T data) {
        T t;
        if (FieldInfo.isPrimitive(data)) {
            return data;
        }
        if (data instanceof GenericData) {
            t = (T) ((GenericData) data).clone();
        } else if (data instanceof ArrayMap) {
            t = (T) ((ArrayMap) data).clone();
        } else {
            t = (T) ClassInfo.newInstance(data.getClass());
        }
        cloneInternal(data, t);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void cloneInternal(final Object src, final Object dest) {
        Class<?> cls = src.getClass();
        if (Collection.class.isAssignableFrom(cls)) {
            Collection<Object> collection = (Collection) src;
            if (ArrayList.class.isAssignableFrom(cls)) {
                ((ArrayList) dest).ensureCapacity(collection.size());
            }
            Collection collection2 = (Collection) dest;
            for (Object obj : collection) {
                collection2.add(clone(obj));
            }
            return;
        }
        boolean isAssignableFrom = GenericData.class.isAssignableFrom(cls);
        if (isAssignableFrom || !Map.class.isAssignableFrom(cls)) {
            ClassInfo of = ClassInfo.of(cls);
            for (String str : of.getKeyNames()) {
                FieldInfo fieldInfo = of.getFieldInfo(str);
                if (!fieldInfo.isFinal && (!isAssignableFrom || !fieldInfo.isPrimitive)) {
                    Object value = fieldInfo.getValue(src);
                    if (value != null) {
                        fieldInfo.setValue(dest, clone(value));
                    }
                }
            }
        } else if (ArrayMap.class.isAssignableFrom(cls)) {
            ArrayMap arrayMap = (ArrayMap) dest;
            ArrayMap arrayMap2 = (ArrayMap) src;
            int size = arrayMap2.size();
            for (int i = 0; i < size; i++) {
                Object value2 = arrayMap2.getValue(i);
                if (!FieldInfo.isPrimitive(value2)) {
                    arrayMap.set(i, clone(value2));
                }
            }
        } else {
            Map map = (Map) dest;
            for (Map.Entry entry : (Set<Map.Entry>) ((Map) src).entrySet()) {
                map.put((String) entry.getKey(), clone(entry.getValue()));
            }
        }
    }
}
