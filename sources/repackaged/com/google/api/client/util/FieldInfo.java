package repackaged.com.google.api.client.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public class FieldInfo {
    private static final ThreadLocal<WeakHashMap<Field, FieldInfo>> CACHE = new ThreadLocal<WeakHashMap<Field, FieldInfo>>() { // from class: repackaged.com.google.api.client.util.FieldInfo.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public WeakHashMap<Field, FieldInfo> initialValue() {
            return new WeakHashMap<>();
        }
    };
    public final Field field;
    public final boolean isFinal;
    public final boolean isPrimitive;
    public final String name;
    public final Class<?> type;

    public static FieldInfo of(final Field field) {
        if (field == null) {
            return null;
        }
        WeakHashMap<Field, FieldInfo> weakHashMap = CACHE.get();
        FieldInfo fieldInfo = weakHashMap.get(field);
        if (fieldInfo == null && !Modifier.isStatic(field.getModifiers())) {
            Key key = (Key) field.getAnnotation(Key.class);
            if (key == null) {
                return null;
            }
            String value = key.value();
            if ("##default".equals(value)) {
                value = field.getName();
            }
            FieldInfo fieldInfo2 = new FieldInfo(field, value);
            weakHashMap.put(field, fieldInfo2);
            field.setAccessible(true);
            return fieldInfo2;
        }
        return fieldInfo;
    }

    FieldInfo(final Field field, final String name) {
        this.field = field;
        this.name = name.intern();
        this.isFinal = Modifier.isFinal(field.getModifiers());
        Class<?> type = field.getType();
        this.type = type;
        this.isPrimitive = isPrimitive(type);
    }

    public Object getValue(final Object obj) {
        return getFieldValue(this.field, obj);
    }

    public void setValue(final Object obj, final Object value) {
        setFieldValue(this.field, obj, value);
    }

    public static boolean isPrimitive(final Class<?> fieldClass) {
        return fieldClass.isPrimitive() || fieldClass == Character.class || fieldClass == String.class || fieldClass == Integer.class || fieldClass == Long.class || fieldClass == Short.class || fieldClass == Byte.class || fieldClass == Float.class || fieldClass == Double.class || fieldClass == BigInteger.class || fieldClass == BigDecimal.class || fieldClass == DateTime.class || fieldClass == Boolean.class;
    }

    public static boolean isPrimitive(final Object fieldValue) {
        return fieldValue == null || isPrimitive(fieldValue.getClass());
    }

    public static Object getFieldValue(final Field field, final Object obj) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static void setFieldValue(final Field field, final Object obj, final Object value) {
        if (Modifier.isFinal(field.getModifiers())) {
            Object fieldValue = getFieldValue(field, obj);
            if (value == null) {
                if (fieldValue == null) {
                    return;
                }
            } else if (value.equals(fieldValue)) {
                return;
            }
            String valueOf = String.valueOf(fieldValue);
            String valueOf2 = String.valueOf(value);
            String name = field.getName();
            String name2 = obj.getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48 + String.valueOf(valueOf2).length() + String.valueOf(name).length() + String.valueOf(name2).length());
            sb.append("expected final value <");
            sb.append(valueOf);
            sb.append("> but was <");
            sb.append(valueOf2);
            sb.append("> on ");
            sb.append(name);
            sb.append(" field in ");
            sb.append(name2);
            throw new IllegalArgumentException(sb.toString());
        }
        try {
            field.set(obj, value);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        } catch (SecurityException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static Object parsePrimitiveValue(final Class<?> primitiveClass, final String stringValue) {
        if (stringValue == null || primitiveClass == null || primitiveClass == String.class) {
            return stringValue;
        }
        if (primitiveClass == Character.class || primitiveClass == Character.TYPE) {
            if (stringValue.length() != 1) {
                String valueOf = String.valueOf(primitiveClass);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
                sb.append("expected type Character/char but got ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
            }
            return Character.valueOf(stringValue.charAt(0));
        } else if (primitiveClass == Boolean.class || primitiveClass == Boolean.TYPE) {
            return Boolean.valueOf(stringValue);
        } else {
            if (primitiveClass == Byte.class || primitiveClass == Byte.TYPE) {
                return Byte.valueOf(stringValue);
            }
            if (primitiveClass == Short.class || primitiveClass == Short.TYPE) {
                return Short.valueOf(stringValue);
            }
            if (primitiveClass == Integer.class || primitiveClass == Integer.TYPE) {
                return Integer.valueOf(stringValue);
            }
            if (primitiveClass == Long.class || primitiveClass == Long.TYPE) {
                return Long.valueOf(stringValue);
            }
            if (primitiveClass == Float.class || primitiveClass == Float.TYPE) {
                return Float.valueOf(stringValue);
            }
            if (primitiveClass == Double.class || primitiveClass == Double.TYPE) {
                return Double.valueOf(stringValue);
            }
            if (primitiveClass == DateTime.class) {
                return DateTime.parseRfc3339(stringValue);
            }
            if (primitiveClass == BigInteger.class) {
                return new BigInteger(stringValue);
            }
            if (primitiveClass == BigDecimal.class) {
                return new BigDecimal(stringValue);
            }
            String valueOf2 = String.valueOf(primitiveClass);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 35);
            sb2.append("expected primitive class, but got: ");
            sb2.append(valueOf2);
            throw new IllegalArgumentException(sb2.toString());
        }
    }
}
