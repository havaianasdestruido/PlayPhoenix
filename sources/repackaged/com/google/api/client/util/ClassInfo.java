package repackaged.com.google.api.client.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final class ClassInfo {
    private static final ThreadLocal<WeakHashMap<Class<?>, ClassInfo>> CACHE = new ThreadLocal<WeakHashMap<Class<?>, ClassInfo>>() { // from class: repackaged.com.google.api.client.util.ClassInfo.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public WeakHashMap<Class<?>, ClassInfo> initialValue() {
            return new WeakHashMap<>();
        }
    };
    public final Class<?> clazz;
    private final IdentityHashMap<String, FieldInfo> keyNameToFieldInfoMap;

    public static ClassInfo of(final Class<?> clazz) {
        if (clazz == null) {
            return null;
        }
        WeakHashMap<Class<?>, ClassInfo> weakHashMap = CACHE.get();
        ClassInfo classInfo = weakHashMap.get(clazz);
        if (classInfo == null) {
            ClassInfo classInfo2 = new ClassInfo(clazz);
            weakHashMap.put(clazz, classInfo2);
            return classInfo2;
        }
        return classInfo;
    }

    public FieldInfo getFieldInfo(final String keyName) {
        IdentityHashMap<String, FieldInfo> identityHashMap;
        if (keyName == null || (identityHashMap = this.keyNameToFieldInfoMap) == null) {
            return null;
        }
        return identityHashMap.get(keyName.intern());
    }

    public int getKeyCount() {
        IdentityHashMap<String, FieldInfo> identityHashMap = this.keyNameToFieldInfoMap;
        if (identityHashMap == null) {
            return 0;
        }
        return identityHashMap.size();
    }

    public Collection<String> getKeyNames() {
        IdentityHashMap<String, FieldInfo> identityHashMap = this.keyNameToFieldInfoMap;
        if (identityHashMap == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(identityHashMap.keySet());
    }

    public static <T> T newInstance(final Class<T> clazz) {
        try {
            return clazz.newInstance();
        } catch (IllegalAccessException e) {
            throw handleExceptionForNewInstance(e, clazz);
        } catch (InstantiationException e2) {
            throw handleExceptionForNewInstance(e2, clazz);
        }
    }

    private static IllegalArgumentException handleExceptionForNewInstance(final Exception e, final Class<?> clazz) {
        StringBuilder sb = new StringBuilder("unable to create new instance of class ");
        sb.append(clazz.getName());
        if (Modifier.isAbstract(clazz.getModifiers())) {
            sb.append(" (and) because it is abstract");
        }
        if (clazz.getEnclosingClass() != null && !Modifier.isStatic(clazz.getModifiers())) {
            sb.append(" (and) because it is not static");
        }
        if (!Modifier.isPublic(clazz.getModifiers())) {
            sb.append(" (and) because it is not public");
        } else {
            try {
                clazz.getConstructor(new Class[0]);
            } catch (NoSuchMethodException e2) {
                sb.append(" (and) because it has no public default constructor");
            }
        }
        throw new IllegalArgumentException(sb.toString(), e);
    }

    public static Collection<Object> newCollectionInstance(final Class<?> collectionClass) {
        if (collectionClass == null || collectionClass.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if ((collectionClass.getModifiers() & 1536) == 0) {
            return (Collection) newInstance(collectionClass);
        }
        if (collectionClass.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (collectionClass.isAssignableFrom(TreeSet.class)) {
            return new TreeSet();
        }
        String valueOf = String.valueOf(collectionClass.getName());
        throw new IllegalArgumentException(valueOf.length() != 0 ? "no default collection class defined for class: ".concat(valueOf) : new String("no default collection class defined for class: "));
    }

    public static Map<String, Object> newMapInstance(final Class<?> mapClass) {
        if (mapClass != null && (mapClass.getModifiers() & 1536) == 0) {
            return (Map) newInstance(mapClass);
        }
        if (mapClass == null || mapClass.isAssignableFrom(ArrayMap.class)) {
            return ArrayMap.create();
        }
        if (mapClass == null || mapClass.isAssignableFrom(TreeMap.class)) {
            return new TreeMap();
        }
        String valueOf = String.valueOf(mapClass.getName());
        throw new IllegalArgumentException(valueOf.length() != 0 ? "no default map class defined for class: ".concat(valueOf) : new String("no default map class defined for class: "));
    }

    public static Class<?> getCollectionParameter(final Field field) {
        if (field != null) {
            Type genericType = field.getGenericType();
            if (genericType instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
                if (actualTypeArguments.length == 1 && (actualTypeArguments[0] instanceof Class)) {
                    return (Class) actualTypeArguments[0];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static Class<?> getMapValueParameter(final Field field) {
        if (field != null) {
            return getMapValueParameter(field.getGenericType());
        }
        return null;
    }

    public static Class<?> getMapValueParameter(final Type genericType) {
        if (genericType instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
            if (actualTypeArguments.length == 2 && (actualTypeArguments[1] instanceof Class)) {
                return (Class) actualTypeArguments[1];
            }
            return null;
        }
        return null;
    }

    private ClassInfo(final Class<?> clazz) {
        Field[] declaredFields;
        IdentityHashMap<String, FieldInfo> identityHashMap;
        this.clazz = clazz;
        Class<? super Object> superclass = clazz.getSuperclass();
        IdentityHashMap<String, FieldInfo> identityHashMap2 = new IdentityHashMap<>();
        if (superclass != null && (identityHashMap = of(superclass).keyNameToFieldInfoMap) != null) {
            identityHashMap2.putAll(identityHashMap);
        }
        for (Field field : clazz.getDeclaredFields()) {
            FieldInfo of = FieldInfo.of(field);
            if (of != null) {
                String str = of.name;
                FieldInfo fieldInfo = identityHashMap2.get(str);
                if (fieldInfo != null) {
                    String valueOf = String.valueOf(field);
                    String valueOf2 = String.valueOf(fieldInfo.field);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 45 + String.valueOf(valueOf2).length());
                    sb.append("two fields have the same data key name: ");
                    sb.append(valueOf);
                    sb.append(" and ");
                    sb.append(valueOf2);
                    throw new IllegalArgumentException(sb.toString());
                }
                identityHashMap2.put(str, of);
            }
        }
        if (identityHashMap2.isEmpty()) {
            this.keyNameToFieldInfoMap = null;
        } else {
            this.keyNameToFieldInfoMap = identityHashMap2;
        }
    }
}
